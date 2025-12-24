package br.com.gmarqueszx.photovoltaicmanager.domain.exception;

public class PowerPlantComponentsNotFoundException extends EntityNotFoundException {
    public PowerPlantComponentsNotFoundException(String message) {
        super(message);
    }

    public PowerPlantComponentsNotFoundException(Long componentsId) {
        this("No photovoltaic power plant components were found with this id: " + componentsId +
                ".");
    }
}
