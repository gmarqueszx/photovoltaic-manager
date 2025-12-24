package br.com.gmarqueszx.photovoltaicmanager.domain.exception;

public class PhotovoltaicPowerPlantNotFoundException extends EntityNotFoundException{

    public PhotovoltaicPowerPlantNotFoundException(String message) {
        super(message);
    }

    public PhotovoltaicPowerPlantNotFoundException(Long powerPlantId) {
        this("No photovoltaic power plants were found with this id: " + powerPlantId + ".");
    }
}
