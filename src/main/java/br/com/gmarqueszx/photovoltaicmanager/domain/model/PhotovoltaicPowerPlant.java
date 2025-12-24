package br.com.gmarqueszx.photovoltaicmanager.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity(name = "photovoltaic_power_plant")
@Table(name = "photovoltaic_power_plant")
public class PhotovoltaicPowerPlant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @NotBlank
    private String owner;

    @Embedded
    private Address address;

    @OneToOne
    @PrimaryKeyJoinColumn(name = "power_plant_components_id")
    private PowerPlantComponents powerPlantComponents;
}
