package br.com.gmarqueszx.photovoltaicmanager.api.dto.input;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressInput {
    private String street;

    private String number;

    private String neighborhood;

    @NotBlank
    private String city;

    @NotBlank
    private String state;

    private String country;

    private String zipcode;
}

