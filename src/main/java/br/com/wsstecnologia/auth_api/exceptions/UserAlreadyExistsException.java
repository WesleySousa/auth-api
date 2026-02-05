package br.com.wsstecnologia.auth_api.exceptions;

public class UserAlreadyExistsException extends ClientException {
    public UserAlreadyExistsException() {
        super("User already exists");
    }
}
