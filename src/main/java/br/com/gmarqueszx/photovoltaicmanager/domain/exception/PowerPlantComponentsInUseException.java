package br.com.gmarqueszx.photovoltaicmanager.domain.exception;

public class PowerPlantComponentsInUseException extends EntityInUseException {
    public PowerPlantComponentsInUseException(String message) {
        super(message);
    }

    public PowerPlantComponentsInUseException(Long componentsId) {
        this("This entity could not be deleted because it is in use.");
    }
}
