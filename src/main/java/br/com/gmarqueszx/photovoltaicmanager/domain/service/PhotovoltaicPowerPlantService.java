package br.com.gmarqueszx.photovoltaicmanager.domain.service;

import br.com.gmarqueszx.photovoltaicmanager.domain.exception.EntityInUseException;
import br.com.gmarqueszx.photovoltaicmanager.domain.exception.PhotovoltaicPowerPlantInUseException;
import br.com.gmarqueszx.photovoltaicmanager.domain.exception.PhotovoltaicPowerPlantNotFoundException;
import br.com.gmarqueszx.photovoltaicmanager.domain.model.PhotovoltaicPowerPlant;
import br.com.gmarqueszx.photovoltaicmanager.domain.repository.PhotovoltaicPowerPlantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhotovoltaicPowerPlantService {
    private final PhotovoltaicPowerPlantRepository photovoltaicPowerPlantRepository;

    @Autowired
    public PhotovoltaicPowerPlantService(PhotovoltaicPowerPlantRepository photovoltaicPowerPlantRepository) {
        this.photovoltaicPowerPlantRepository = photovoltaicPowerPlantRepository;
    }

    public List<PhotovoltaicPowerPlant> findAll() {
        return photovoltaicPowerPlantRepository.findAll();
    }

    public PhotovoltaicPowerPlant findById(Long powerPlantId) {
        return photovoltaicPowerPlantRepository.findById(powerPlantId).orElseThrow(() ->
                new PhotovoltaicPowerPlantNotFoundException(powerPlantId));
    }

    public void deleteById(Long powerPlantId) {
        if (!photovoltaicPowerPlantRepository.existsById(powerPlantId)) {
            throw new PhotovoltaicPowerPlantNotFoundException(powerPlantId);
        }

        try {
            photovoltaicPowerPlantRepository.deleteById(powerPlantId);
        } catch (DataIntegrityViolationException e) {
            throw new PhotovoltaicPowerPlantInUseException(powerPlantId);
        }
    }

    public PhotovoltaicPowerPlant save(PhotovoltaicPowerPlant photovoltaicPowerPlant) {
        return photovoltaicPowerPlantRepository.save(photovoltaicPowerPlant);
    }
}
