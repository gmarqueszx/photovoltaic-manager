package br.com.gmarqueszx.photovoltaicmanager.domain.exception;

public class PhotovoltaicPowerPlantInUseException extends EntityInUseException{

    public PhotovoltaicPowerPlantInUseException(String message) {
        super(message);
    }

    public PhotovoltaicPowerPlantInUseException(Long powerPlantId) {
        this("This entity could not be deleted because it is in use.");
    }
}
