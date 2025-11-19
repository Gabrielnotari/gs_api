package br.com.gs.exception;

public class EntidadeNaoEcontradaException extends Exception{

    public EntidadeNaoEcontradaException() {
    }

    public EntidadeNaoEcontradaException(String message) {
        super(message);
    }
}