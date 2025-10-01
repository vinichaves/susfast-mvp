package br.com.susfast.api.infra.exception;

public class ConflictException extends RuntimeException {
    public ConflictException(String msg) { super(msg); }
}