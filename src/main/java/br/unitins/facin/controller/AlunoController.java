package br.unitins.facin.controller;

import br.unitins.facin.model.Aluno;
import br.unitins.facin.model.Conta;
import br.unitins.facin.repository.AlunoRepository;
import br.unitins.facin.repository.ContaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.time.LocalDate;
import java.util.Optional;

@Controller
public class AlunoController {

    private static final int ANO_MINIMO_NASCIMENTO = 1900;

    private final AlunoRepository alunos;
    private final ContaRepository contas;

    public AlunoController(AlunoRepository alunos, ContaRepository contas) {
        this.alunos = alunos;
        this.contas = contas;
    }

    // O formulário nunca pode definir o id nem a conta do cadastro.
    @InitBinder
    public void protegerCampos(WebDataBinder binder) {
        binder.setDisallowedFields("id", "conta");
    }

    @GetMapping("/")
    public String inicio() {
        return "redirect:/login";
    }

    @GetMapping("/cadastro")
    public String formulario(Model model, Principal principal) {
        Conta conta = buscarConta(principal);
        model.addAttribute("emailConta", conta.getEmail());
        if (!model.containsAttribute("aluno")) {
            Aluno aluno = alunos.findByConta(conta).orElseGet(() -> {
                Aluno novo = new Aluno();
                novo.setEmail(conta.getEmail());
                return novo;
            });
            model.addAttribute("aluno", aluno);
        }
        return "cadastro";
    }

    @PostMapping("/cadastro")
    public String salvar(@Valid Aluno formulario, BindingResult result, Model model,
                         Principal principal, RedirectAttributes redirect) {
        Conta conta = buscarConta(principal);
        model.addAttribute("emailConta", conta.getEmail());
        Aluno existente = alunos.findByConta(conta).orElse(null);

        // Data de nascimento: de 1900 até hoje (o @Past já recusa datas futuras).
        LocalDate nascimento = formulario.getDataNascimento();
        if (nascimento != null && !result.hasFieldErrors("dataNascimento")
                && nascimento.getYear() < ANO_MINIMO_NASCIMENTO) {
            result.rejectValue("dataNascimento", "anoInvalido",
                    "A data de nascimento deve estar entre 1900 e hoje.");
        }

        // CPF repetido em outro cadastro (o próprio cadastro não conta).
        String cpfDigitos = formulario.getCpf() == null ? null : formulario.getCpf().replaceAll("\\D", "");
        if (!result.hasFieldErrors("cpf")) {
            Optional<Aluno> dono = alunos.findByCpf(cpfDigitos);
            if (dono.isPresent() && !mesmoCadastro(dono.get(), existente)) {
                result.rejectValue("cpf", "duplicado", "Já existe um cadastro com este CPF.");
            }
        }

        // O e-mail do cadastro é sempre o da conta; só conferimos se outro cadastro antigo já o usa.
        Optional<Aluno> donoEmail = alunos.findByEmail(conta.getEmail());
        if (donoEmail.isPresent() && !mesmoCadastro(donoEmail.get(), existente)) {
            result.rejectValue("email", "duplicado", "Já existe um cadastro com este e-mail.");
        }

        if (result.hasErrors()) {
            return "cadastro";
        }

        Aluno destino = existente != null ? existente : new Aluno();
        copiarDados(formulario, destino);
        destino.setCpf(cpfDigitos);
        destino.setEmail(conta.getEmail());
        destino.setConta(conta);
        alunos.save(destino);

        redirect.addFlashAttribute("mensagem", "Cadastro salvo com sucesso!");
        return "redirect:/cadastro";
    }

    private Conta buscarConta(Principal principal) {
        return contas.findByEmail(principal.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN));
    }

    private boolean mesmoCadastro(Aluno a, Aluno b) {
        return b != null && a.getId().equals(b.getId());
    }

    private void copiarDados(Aluno origem, Aluno destino) {
        destino.setNome(origem.getNome());
        destino.setEstadoCivil(origem.getEstadoCivil());
        destino.setNacionalidade(origem.getNacionalidade());
        destino.setSexo(origem.getSexo());
        destino.setDataNascimento(origem.getDataNascimento());
        destino.setNaturalidade(origem.getNaturalidade());
        destino.setNomeMae(origem.getNomeMae());
        destino.setNomePai(origem.getNomePai());
        destino.setFormacao(origem.getFormacao());
        destino.setCidadeEstadoFormacao(origem.getCidadeEstadoFormacao());
        destino.setGrau(origem.getGrau());
        destino.setAnoConclusao(origem.getAnoConclusao());
        destino.setEndereco(origem.getEndereco());
        destino.setTelefone(origem.getTelefone());
    }
}
