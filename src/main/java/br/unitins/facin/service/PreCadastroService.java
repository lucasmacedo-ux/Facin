package br.unitins.facin.service;

import br.unitins.facin.model.Conta;
import br.unitins.facin.repository.ContaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class PreCadastroService {

    public enum Resultado { ENVIADO, AGUARDAR, JA_CADASTRADO }

    private static final int VALIDADE_MINUTOS = 10;
    private static final int MAXIMO_TENTATIVAS = 5;
    private static final int ESPERA_REENVIO_SEGUNDOS = 60;

    private final ContaRepository contas;
    private final PasswordEncoder encoder;
    private final EnviadorDeCodigo enviador;
    private final SecureRandom aleatorio = new SecureRandom();

    // Domínio aceito no pré-cadastro. Para trocar, defina facin.dominio-permitido no application.properties.
    @Value("${facin.dominio-permitido:mail.uft.edu.br}")
    private String dominioPermitido;

    public PreCadastroService(ContaRepository contas, PasswordEncoder encoder, EnviadorDeCodigo enviador) {
        this.contas = contas;
        this.encoder = encoder;
        this.enviador = enviador;
    }

    public String getDominio() {
        return "@" + dominioPermitido;
    }

    /** Aceita somente o domínio inteiro configurado (nada de "mail.uft.edu.br.outro.com"). */
    public boolean emailPermitido(String email) {
        if (email == null) {
            return false;
        }
        String e = email.trim().toLowerCase();
        int arroba = e.indexOf('@');
        if (arroba <= 0 || arroba != e.lastIndexOf('@')) {
            return false;
        }
        String usuario = e.substring(0, arroba);
        String dominio = e.substring(arroba + 1);
        return usuario.matches("[a-z0-9._+-]+") && dominio.equals(dominioPermitido.toLowerCase());
    }

    @Transactional
    public Resultado solicitarCodigo(String emailInformado) {
        String email = emailInformado.trim().toLowerCase();
        Conta conta = contas.findByEmail(email).orElseGet(() -> {
            Conta nova = new Conta();
            nova.setEmail(email);
            return nova;
        });

        if (conta.isVerificada()) {
            return Resultado.JA_CADASTRADO;
        }

        LocalDateTime agora = LocalDateTime.now();
        if (conta.getUltimoEnvioEm() != null
                && conta.getUltimoEnvioEm().plusSeconds(ESPERA_REENVIO_SEGUNDOS).isAfter(agora)) {
            return Resultado.AGUARDAR;
        }

        String codigo = String.format("%06d", aleatorio.nextInt(1_000_000));
        conta.setCodigoHash(encoder.encode(codigo));
        conta.setCodigoExpiraEm(agora.plusMinutes(VALIDADE_MINUTOS));
        conta.setTentativasCodigo(0);
        conta.setUltimoEnvioEm(agora);
        contas.save(conta);

        enviador.enviar(email, codigo);
        return Resultado.ENVIADO;
    }

    /** Confere o código e, se estiver certo, cria a senha e ativa a conta. */
    @Transactional
    public boolean confirmar(String emailInformado, String codigo, String senha) {
        Conta conta = contas.findByEmail(emailInformado.trim().toLowerCase()).orElse(null);
        if (conta == null || conta.isVerificada() || conta.getCodigoHash() == null) {
            return false;
        }
        if (conta.getCodigoExpiraEm().isBefore(LocalDateTime.now())
                || conta.getTentativasCodigo() >= MAXIMO_TENTATIVAS) {
            return false;
        }

        if (!encoder.matches(codigo, conta.getCodigoHash())) {
            conta.setTentativasCodigo(conta.getTentativasCodigo() + 1);
            contas.save(conta);
            return false;
        }

        conta.setSenhaHash(encoder.encode(senha));
        conta.setVerificada(true);
        conta.setCodigoHash(null);
        conta.setCodigoExpiraEm(null);
        conta.setTentativasCodigo(0);
        contas.save(conta);
        return true;
    }
}
