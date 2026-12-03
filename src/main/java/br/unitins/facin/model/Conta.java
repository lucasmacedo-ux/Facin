package br.unitins.facin.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

/** Conta de acesso do aluno, criada no pré-cadastro com e-mail institucional. */
@Entity
@Table(name = "contas")
public class Conta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 120)
    private String email;

    // Hash BCrypt da senha; só existe depois que o e-mail é confirmado.
    @Column(name = "senha_hash", length = 100)
    private String senhaHash;

    @Column(nullable = false)
    private boolean verificada;

    // Hash BCrypt do código de 6 dígitos (o código em si nunca é gravado).
    @Column(name = "codigo_hash", length = 100)
    private String codigoHash;

    @Column(name = "codigo_expira_em")
    private LocalDateTime codigoExpiraEm;

    @Column(name = "tentativas_codigo", nullable = false)
    private int tentativasCodigo;

    @Column(name = "ultimo_envio_em")
    private LocalDateTime ultimoEnvioEm;

    public Long getId() { return id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenhaHash() { return senhaHash; }
    public void setSenhaHash(String senhaHash) { this.senhaHash = senhaHash; }

    public boolean isVerificada() { return verificada; }
    public void setVerificada(boolean verificada) { this.verificada = verificada; }

    public String getCodigoHash() { return codigoHash; }
    public void setCodigoHash(String codigoHash) { this.codigoHash = codigoHash; }

    public LocalDateTime getCodigoExpiraEm() { return codigoExpiraEm; }
    public void setCodigoExpiraEm(LocalDateTime codigoExpiraEm) { this.codigoExpiraEm = codigoExpiraEm; }

    public int getTentativasCodigo() { return tentativasCodigo; }
    public void setTentativasCodigo(int tentativasCodigo) { this.tentativasCodigo = tentativasCodigo; }

    public LocalDateTime getUltimoEnvioEm() { return ultimoEnvioEm; }
    public void setUltimoEnvioEm(LocalDateTime ultimoEnvioEm) { this.ultimoEnvioEm = ultimoEnvioEm; }
}
