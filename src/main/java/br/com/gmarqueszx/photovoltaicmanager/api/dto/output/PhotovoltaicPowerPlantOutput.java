package br.com.gmarqueszx.photovoltaicmanager.api.dto.output;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PhotovoltaicPowerPlantOutput {
    private Long id;
    private String owner;
    private AddressOutput address;
    private PowerPlantComponentsOutput powerPlantComponents;
}
