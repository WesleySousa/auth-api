package br.com.wsstecnologia.auth_api.exceptions;

public abstract class ClientException extends RuntimeException {
    public ClientException(String message) {
        super(message);
    }
}
