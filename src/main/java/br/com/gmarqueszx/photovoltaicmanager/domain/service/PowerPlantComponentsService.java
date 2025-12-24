package br.com.gmarqueszx.photovoltaicmanager.domain.service;

import br.com.gmarqueszx.photovoltaicmanager.domain.exception.PhotovoltaicPowerPlantNotFoundException;
import br.com.gmarqueszx.photovoltaicmanager.domain.exception.PowerPlantComponentsInUseException;
import br.com.gmarqueszx.photovoltaicmanager.domain.exception.PowerPlantComponentsNotFoundException;
import br.com.gmarqueszx.photovoltaicmanager.domain.model.PhotovoltaicPowerPlant;
import br.com.gmarqueszx.photovoltaicmanager.domain.model.PowerPlantComponents;
import br.com.gmarqueszx.photovoltaicmanager.domain.repository.PhotovoltaicPowerPlantRepository;
import br.com.gmarqueszx.photovoltaicmanager.domain.repository.PowerPlantComponentsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.List;
import java.util.Optional;

@Service
public class PowerPlantComponentsService {
    private final PowerPlantComponentsRepository powerPlantComponentsRepository;
    private final PhotovoltaicPowerPlantRepository photovoltaicPowerPlantRepository;

    @Autowired
    public PowerPlantComponentsService(PowerPlantComponentsRepository powerPlantComponentsRepository, PhotovoltaicPowerPlantRepository photovoltaicPowerPlantRepository) {
        this.powerPlantComponentsRepository = powerPlantComponentsRepository;
        this.photovoltaicPowerPlantRepository = photovoltaicPowerPlantRepository;
    }

    public List<PowerPlantComponents> findAll() {
        return powerPlantComponentsRepository.findAll();
    }

    public PowerPlantComponents findById(Long componentId) {
        return powerPlantComponentsRepository.findById(componentId).orElseThrow(() ->
                new PowerPlantComponentsNotFoundException(componentId));
    }

    public void deleteById(Long componentId) {
        if (!powerPlantComponentsRepository.existsById(componentId)) {
            throw new PowerPlantComponentsNotFoundException(componentId);
        }

        try {
            powerPlantComponentsRepository.deleteById(componentId);
        } catch (DataIntegrityViolationException e) {
            throw new PowerPlantComponentsInUseException(componentId);
        }
    }

    public PowerPlantComponents save(PowerPlantComponents powerPlantComponents) {
        Long powerPlantId = powerPlantComponents.getPhotovoltaicPowerPlant().getId();
        PhotovoltaicPowerPlant photovoltaicPowerPlant =
                photovoltaicPowerPlantRepository.findById(powerPlantId).orElseThrow(() -> new
                        PhotovoltaicPowerPlantNotFoundException(powerPlantId));

        return powerPlantComponentsRepository.save(powerPlantComponents);
    }

}
