package br.com.gmarqueszx.photovoltaicmanager.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity(name = "power_plant_components")
@Table(name = "power_plant_components")
public class PowerPlantComponents {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @NotBlank
    @Column(name = "inverter_brand")
    private String inverterBrand;

    @Column(name = "inverter_model")
    private String inverterModel;

    @NotNull
    @PositiveOrZero
    @Column(name = "inverter_power_w")
    //measured in Watts(W)
    private Integer inverterPowerW;

    @NotBlank
    @Column(name = "module_brand")
    private String moduleBrand;

    @Column(name = "module_model")
    private String moduleModel;

    @NotNull
    @PositiveOrZero
    @Column(name = "module_power_w")
    //measured in Watts(W)
    private Integer modulePowerW;

    @NotNull
    @PositiveOrZero
    @Column(name = "modules_installed")
    private Integer modulesInstalled;

    private BigDecimal kwp;

    @NotNull
    @OneToOne(mappedBy = "powerPlantComponents")
    @PrimaryKeyJoinColumn(name = "photovoltaic_power_plant_id")
    private PhotovoltaicPowerPlant photovoltaicPowerPlant;

    @PrePersist
    @PreUpdate
    public void assingKwp() {
        BigDecimal powerW = BigDecimal.valueOf(modulePowerW);
        BigDecimal qty = BigDecimal.valueOf(modulesInstalled);

        this.kwp = powerW
                .multiply(qty)
                .divide(BigDecimal.valueOf(1000), 2, RoundingMode.HALF_UP);
    }
}
