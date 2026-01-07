package br.com.gmarqueszx.photovoltaicmanager.api.mapper;

import br.com.gmarqueszx.photovoltaicmanager.api.dto.input.PhotovoltaicPowerPlantInput;
import br.com.gmarqueszx.photovoltaicmanager.api.dto.output.PhotovoltaicPowerPlantOutput;
import br.com.gmarqueszx.photovoltaicmanager.domain.model.PhotovoltaicPowerPlant;
import br.com.gmarqueszx.photovoltaicmanager.domain.model.PowerPlantComponents;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PhotovoltaicPowerPlantMapper {
    PhotovoltaicPowerPlantOutput toDto(PhotovoltaicPowerPlant photovoltaicPowerPlant);
    PhotovoltaicPowerPlant toEntity(PhotovoltaicPowerPlantInput photovoltaicPowerPlantInput);
    List<PhotovoltaicPowerPlantOutput> toCollectionDto(List<PhotovoltaicPowerPlant> photovoltaicPowerPlants);
}
