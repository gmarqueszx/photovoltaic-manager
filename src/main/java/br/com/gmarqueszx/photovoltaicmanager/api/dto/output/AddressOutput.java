package br.com.gmarqueszx.photovoltaicmanager.api.dto.output;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressOutput {
    private String street;
    private String number;
    private String neighborhood;
    private String city;
    private String state;
    private String country;
    private String zipcode;
}
