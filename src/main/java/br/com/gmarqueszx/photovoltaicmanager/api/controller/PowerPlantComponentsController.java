package br.com.gmarqueszx.photovoltaicmanager.api.controller;

import br.com.gmarqueszx.photovoltaicmanager.domain.model.PowerPlantComponents;
import br.com.gmarqueszx.photovoltaicmanager.domain.service.PowerPlantComponentsService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/power-plant-components")
public class PowerPlantComponentsController {
    private final PowerPlantComponentsService powerPlantComponentsService;

    @Autowired
    public PowerPlantComponentsController(PowerPlantComponentsService powerPlantComponentsService) {
        this.powerPlantComponentsService = powerPlantComponentsService;
    }

    @GetMapping
    public List<PowerPlantComponents> findAll() {
        return powerPlantComponentsService.findAll();
    }

    @GetMapping("/{componentId}")
    public PowerPlantComponents findById(@PathVariable Long componentId) {
        return powerPlantComponentsService.findById(componentId);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public PowerPlantComponents create(@RequestBody @Valid PowerPlantComponents powerPlantComponents) {
        return powerPlantComponentsService.save(powerPlantComponents);
    }

    @PutMapping("/{componentId}")
    public PowerPlantComponents update(@PathVariable Long componentId,
                                       @RequestBody @Valid PowerPlantComponents powerPlantComponents) {
        PowerPlantComponents oldComponents =
                powerPlantComponentsService.findById(componentId);
        BeanUtils.copyProperties(powerPlantComponents, oldComponents, "id");
        return powerPlantComponentsService.save(oldComponents);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{componentId}")
    public void deleteById(@PathVariable Long componentId) {
        powerPlantComponentsService.deleteById(componentId);
    }
}
