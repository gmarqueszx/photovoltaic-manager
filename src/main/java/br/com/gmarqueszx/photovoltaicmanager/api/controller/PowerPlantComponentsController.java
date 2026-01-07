package br.com.gmarqueszx.photovoltaicmanager.api.controller;

import br.com.gmarqueszx.photovoltaicmanager.api.dto.input.PowerPlantComponentsInput;
import br.com.gmarqueszx.photovoltaicmanager.api.dto.output.PowerPlantComponentsOutput;
import br.com.gmarqueszx.photovoltaicmanager.api.mapper.PowerPlantComponentsMapper;
import br.com.gmarqueszx.photovoltaicmanager.domain.model.PhotovoltaicPowerPlant;
import br.com.gmarqueszx.photovoltaicmanager.domain.model.PowerPlantComponents;
import br.com.gmarqueszx.photovoltaicmanager.domain.service.PhotovoltaicPowerPlantService;
import br.com.gmarqueszx.photovoltaicmanager.domain.service.PowerPlantComponentsService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/power-plant-components")
public class PowerPlantComponentsController {
    private final PowerPlantComponentsService powerPlantComponentsService;
    private final PowerPlantComponentsMapper powerPlantComponentsMapper;
    private final PhotovoltaicPowerPlantService photovoltaicPowerPlantService;

    @Autowired
    public PowerPlantComponentsController(PowerPlantComponentsService powerPlantComponentsService, PowerPlantComponentsMapper powerPlantComponentsMapper, PhotovoltaicPowerPlantService photovoltaicPowerPlantService) {
        this.powerPlantComponentsService = powerPlantComponentsService;
        this.powerPlantComponentsMapper = powerPlantComponentsMapper;
        this.photovoltaicPowerPlantService = photovoltaicPowerPlantService;
    }

    @GetMapping
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(
                powerPlantComponentsMapper.toCollectionDto(
                        powerPlantComponentsService.findAll()
                )
        );
    }

    @GetMapping("/{componentId}")
    public ResponseEntity<?> findById(@PathVariable Long componentId) {
        return ResponseEntity.ok(
                powerPlantComponentsMapper.toDto(
                        powerPlantComponentsService.findById(componentId)
                )
        );
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody @Valid PowerPlantComponentsInput input) {
        PowerPlantComponents savedEntity = powerPlantComponentsService.save(
                powerPlantComponentsMapper.toEntity(input)
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(
                powerPlantComponentsMapper.toDto(savedEntity));
    }

    @PutMapping("/{componentId}")
    public ResponseEntity<?> update(@PathVariable Long componentId,
                                       @RequestBody @Valid PowerPlantComponentsInput input) {
        PowerPlantComponents existingEntity =
                powerPlantComponentsService.findById(componentId);
        BeanUtils.copyProperties(input, existingEntity, "id", "photovoltaicPowerPlant");


        PhotovoltaicPowerPlant powerPlant =
                photovoltaicPowerPlantService.findById(input.getPhotovoltaicPowerPlant().getId());
        existingEntity.setPhotovoltaicPowerPlant(powerPlant);

        PowerPlantComponents updatedEntity =
                powerPlantComponentsService.save(existingEntity);

        return ResponseEntity.ok(powerPlantComponentsMapper.toDto(updatedEntity));
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{componentId}")
    public void deleteById(@PathVariable Long componentId) {
        powerPlantComponentsService.deleteById(componentId);
    }
}
