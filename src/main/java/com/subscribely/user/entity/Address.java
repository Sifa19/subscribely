package com.subscribely.user.entity;

import com.subscribely.user.dto.AddressDto;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Embeddable
public class Address {
    
    private String street;
    private String city;
    private String state;
    private String postalCode;
    private String country;

    public Address(AddressDto addressDto){
        this.street = addressDto.getStreet();
        this.city = addressDto.getCity();
        this.state = addressDto.getState();
        this.postalCode = addressDto.getPostalCode();
        this.country = addressDto.getCountry();
    }

}
