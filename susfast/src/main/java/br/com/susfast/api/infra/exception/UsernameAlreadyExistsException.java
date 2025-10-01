package br.com.susfast.api.infra.exception;

public class UsernameAlreadyExistsException extends RuntimeException {
    public UsernameAlreadyExistsException(String u) { super("Username already exists: " + u); }
}