package br.unitins.facin.service;

/** Entrega o código de verificação ao aluno. Hoje só existe a versão de desenvolvimento (terminal). */
public interface EnviadorDeCodigo {

    void enviar(String email, String codigo);
}
