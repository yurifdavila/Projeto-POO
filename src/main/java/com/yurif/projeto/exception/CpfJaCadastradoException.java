package com.yurif.projeto.exception;

public class CpfJaCadastradoException extends IllegalArgumentException {
    public CpfJaCadastradoException(String mensagem) {
        super(mensagem);
    }
}
