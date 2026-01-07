package br.com.gmarqueszx.photovoltaicmanager.api.controller;

import br.com.gmarqueszx.photovoltaicmanager.api.dto.input.PhotovoltaicPowerPlantInput;
import br.com.gmarqueszx.photovoltaicmanager.api.dto.output.PhotovoltaicPowerPlantOutput;
import br.com.gmarqueszx.photovoltaicmanager.api.mapper.PhotovoltaicPowerPlantMapper;
import br.com.gmarqueszx.photovoltaicmanager.domain.model.PhotovoltaicPowerPlant;
import br.com.gmarqueszx.photovoltaicmanager.domain.service.PhotovoltaicPowerPlantService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/photovoltaic-power-plants")
public class PhotovoltaicPowerPlantController {
    private final PhotovoltaicPowerPlantService photovoltaicPowerPlantService;
    private final PhotovoltaicPowerPlantMapper photovoltaicPowerPlantMapper;

    @Autowired
    public PhotovoltaicPowerPlantController(PhotovoltaicPowerPlantService photovoltaicPowerPlantService, PhotovoltaicPowerPlantMapper photovoltaicPowerPlantMapper) {
        this.photovoltaicPowerPlantService = photovoltaicPowerPlantService;
        this.photovoltaicPowerPlantMapper = photovoltaicPowerPlantMapper;
    }

    @GetMapping
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(
                photovoltaicPowerPlantMapper.toCollectionDto(
                        photovoltaicPowerPlantService.findAll())
        );
    }

    @GetMapping(value = "/{powerPlantId}")
    public ResponseEntity<?> findById(@PathVariable Long powerPlantId) {
        return ResponseEntity.ok(
                photovoltaicPowerPlantMapper.toDto(
                        photovoltaicPowerPlantService.findById(powerPlantId))
        );
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ResponseEntity<?> create(@RequestBody @Valid PhotovoltaicPowerPlantInput input) {
        PhotovoltaicPowerPlant savedEntity = photovoltaicPowerPlantService.save
                (photovoltaicPowerPlantMapper.toEntity(input));

        PhotovoltaicPowerPlantOutput output = photovoltaicPowerPlantMapper.toDto(savedEntity);

        return ResponseEntity.status(HttpStatus.CREATED).body(output);
    }

    @PutMapping(value = "/{powerPlantId}")
    public ResponseEntity<?> update(@PathVariable Long powerPlantId,
                                         @RequestBody @Valid PhotovoltaicPowerPlantInput input) {
        PhotovoltaicPowerPlant existingEntity =
                photovoltaicPowerPlantService.findById(powerPlantId);

        BeanUtils.copyProperties(input, existingEntity, "id");

        PhotovoltaicPowerPlant savedEntity = photovoltaicPowerPlantService.save(existingEntity);

        return ResponseEntity.ok(photovoltaicPowerPlantMapper.toDto(savedEntity));
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping(value = "/{powerPlantId}")
    public void deleteById(@PathVariable Long powerPlantId) {
        photovoltaicPowerPlantService.deleteById(powerPlantId);
    }

}
