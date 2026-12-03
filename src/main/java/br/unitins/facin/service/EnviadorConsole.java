package br.unitins.facin.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** Modo desenvolvimento: mostra o código no terminal em vez de enviar e-mail. */
@Component
public class EnviadorConsole implements EnviadorDeCodigo {

    private static final Logger log = LoggerFactory.getLogger(EnviadorConsole.class);

    @Override
    public void enviar(String email, String codigo) {
        log.info("[MODO DESENVOLVIMENTO] Código de verificação para {}: {}", email, codigo);
    }
}
