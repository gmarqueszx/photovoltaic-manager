package br.com.gmarqueszx.photovoltaicmanager.api.dto.input;

import br.com.gmarqueszx.photovoltaicmanager.api.dto.input.id.PhotovoltaicPowerPlantIdDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PowerPlantComponentsInput {
    @NotBlank
    private String inverterBrand;

    private String inverterModel;

    @NotNull
    @PositiveOrZero
    private Integer inverterPowerW;

    @NotBlank
    private String moduleBrand;

    private String moduleModel;

    @NotNull
    @PositiveOrZero
    private Integer modulePowerW;

    @NotNull
    @PositiveOrZero
    private Integer modulesInstalled;

    @NotNull
    private PhotovoltaicPowerPlantIdDto photovoltaicPowerPlant;
}
