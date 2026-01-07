package br.com.gmarqueszx.photovoltaicmanager.api.mapper;

import br.com.gmarqueszx.photovoltaicmanager.api.dto.input.PowerPlantComponentsInput;
import br.com.gmarqueszx.photovoltaicmanager.api.dto.output.PowerPlantComponentsOutput;
import br.com.gmarqueszx.photovoltaicmanager.domain.model.PowerPlantComponents;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PowerPlantComponentsMapper {
    PowerPlantComponentsOutput toDto(PowerPlantComponents powerPlantComponents);
    PowerPlantComponents toEntity(PowerPlantComponentsInput powerPlantComponentsInput);
    List<PowerPlantComponentsOutput> toCollectionDto(List<PowerPlantComponents> powerPlantComponents);
}
