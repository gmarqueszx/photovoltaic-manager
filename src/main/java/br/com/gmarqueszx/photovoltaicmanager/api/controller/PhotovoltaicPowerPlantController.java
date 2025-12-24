package br.com.gmarqueszx.photovoltaicmanager.api.controller;

import br.com.gmarqueszx.photovoltaicmanager.domain.model.PhotovoltaicPowerPlant;
import br.com.gmarqueszx.photovoltaicmanager.domain.service.PhotovoltaicPowerPlantService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/photovoltaic-power-plants")
public class PhotovoltaicPowerPlantController {
    private final PhotovoltaicPowerPlantService photovoltaicPowerPlantService;

    @Autowired
    public PhotovoltaicPowerPlantController(PhotovoltaicPowerPlantService photovoltaicPowerPlantService) {
        this.photovoltaicPowerPlantService = photovoltaicPowerPlantService;
    }

    @GetMapping
    public List<PhotovoltaicPowerPlant> findAll() {
        return photovoltaicPowerPlantService.findAll();
    }

    @GetMapping(value = "/{powerPlantId}")
    public PhotovoltaicPowerPlant findById(@PathVariable Long powerPlantId) {
        return photovoltaicPowerPlantService.findById(powerPlantId);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public PhotovoltaicPowerPlant create(@RequestBody @Valid PhotovoltaicPowerPlant photovoltaicPowerPlant) {
        return photovoltaicPowerPlantService.save(photovoltaicPowerPlant);
    }

    @PutMapping(value = "/{powerPlantId}")
    public PhotovoltaicPowerPlant update(@PathVariable Long powerPlantId,
                                         @RequestBody @Valid PhotovoltaicPowerPlant photovoltaicPowerPlant) {
        PhotovoltaicPowerPlant oldPowerPlant = photovoltaicPowerPlantService.findById(powerPlantId);
        BeanUtils.copyProperties(photovoltaicPowerPlant, oldPowerPlant, "id");
        return photovoltaicPowerPlantService.save(oldPowerPlant);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping(value = "/{powerPlantId}")
    public void deleteById(@PathVariable Long powerPlantId) {
        photovoltaicPowerPlantService.deleteById(powerPlantId);
    }

}
