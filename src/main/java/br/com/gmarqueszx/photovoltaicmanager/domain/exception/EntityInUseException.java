package br.com.gmarqueszx.photovoltaicmanager.domain.exception;

public class EntityInUseException extends BusinessLogicException {
    public EntityInUseException(String message) {
        super(message);
    }
}
