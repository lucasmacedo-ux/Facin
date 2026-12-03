package br.unitins.facin.controller;

import br.unitins.facin.service.PreCadastroService;
import br.unitins.facin.service.PreCadastroService.Resultado;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.regex.Pattern;

@Controller
public class PreCadastroController {

    // De 8 a 72 caracteres (limite do BCrypt), com pelo menos uma letra e um número.
    private static final Pattern SENHA_VALIDA = Pattern.compile("^(?=.*[A-Za-z])(?=.*\\d).{8,72}$");

    private final PreCadastroService servico;

    public PreCadastroController(PreCadastroService servico) {
        this.servico = servico;
    }

    @GetMapping("/pre-cadastro")
    public String formulario(Model model) {
        model.addAttribute("dominio", servico.getDominio());
        return "pre-cadastro";
    }

    @PostMapping("/pre-cadastro")
    public String solicitar(@RequestParam String email, Model model, RedirectAttributes redirect) {
        if (!servico.emailPermitido(email)) {
            model.addAttribute("dominio", servico.getDominio());
            model.addAttribute("email", email);
            model.addAttribute("erro", "Use seu e-mail institucional (" + servico.getDominio() + ").");
            return "pre-cadastro";
        }

        Resultado resultado = servico.solicitarCodigo(email);
        if (resultado == Resultado.AGUARDAR) {
            redirect.addFlashAttribute("aviso", "Aguarde 1 minuto para pedir um novo código.");
        } else {
            // Mesma mensagem para e-mail novo ou já cadastrado, para não revelar quem tem conta.
            redirect.addFlashAttribute("aviso",
                    "Se o e-mail puder ser cadastrado, enviamos um código de 6 dígitos. Ele vale por 10 minutos.");
        }
        redirect.addAttribute("email", email.trim().toLowerCase());
        return "redirect:/verificar";
    }

    @GetMapping("/verificar")
    public String formularioCodigo(@RequestParam(required = false) String email, Model model) {
        model.addAttribute("email", email == null ? "" : email);
        return "verificar";
    }

    @PostMapping("/verificar")
    public String confirmar(@RequestParam String email, @RequestParam String codigo,
                            @RequestParam String senha, @RequestParam String confirmacao,
                            Model model, RedirectAttributes redirect) {
        model.addAttribute("email", email);

        if (!codigo.matches("\\d{6}")) {
            model.addAttribute("erro", "Informe o código de 6 dígitos.");
            return "verificar";
        }
        if (!senha.equals(confirmacao)) {
            model.addAttribute("erro", "As senhas não conferem.");
            return "verificar";
        }
        if (!SENHA_VALIDA.matcher(senha).matches()) {
            model.addAttribute("erro", "A senha deve ter de 8 a 72 caracteres, com letras e números.");
            return "verificar";
        }
        if (!servico.confirmar(email, codigo, senha)) {
            model.addAttribute("erro", "Código inválido ou expirado. Solicite um novo código.");
            return "verificar";
        }

        redirect.addAttribute("conta", "criada");
        return "redirect:/login";
    }
}
