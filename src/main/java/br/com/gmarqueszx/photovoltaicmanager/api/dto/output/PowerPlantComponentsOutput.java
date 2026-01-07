package br.com.gmarqueszx.photovoltaicmanager.api.dto.output;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class PowerPlantComponentsOutput {
    private Long id;
    private String inverterBrand;
    private String inverterModel;
    private Integer inverterPowerW;
    private String moduleBrand;
    private String moduleModel;
    private Integer modulePowerW;
    private Integer modulesInstalled;
    private BigDecimal kwp;
    private PhotovoltaicPowerPlantOutput photovoltaicPowerPlant;
}
