package br.com.gmarqueszx.photovoltaicmanager.api.dto.input;

import br.com.gmarqueszx.photovoltaicmanager.api.dto.input.id.PowerPlantComponentsIdDto;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PhotovoltaicPowerPlantInput {
    @NotBlank
    private String owner;

    private AddressInput address;

    private PowerPlantComponentsIdDto powerPlantComponents;
}
