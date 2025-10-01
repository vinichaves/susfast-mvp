package br.com.susfast.api.infra.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) { super(message); }
}