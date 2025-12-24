package br.com.gmarqueszx.photovoltaicmanager.domain.exception;

public class EntityNotFoundException extends BusinessLogicException {
    public EntityNotFoundException(String message) {
        super(message);
    }
}
