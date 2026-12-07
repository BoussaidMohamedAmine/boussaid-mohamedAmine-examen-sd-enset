package com.app.beneficiaireservice.commonapi.events;

import com.app.beneficiaireservice.commonapi.enums.PersonType;



public record BenificiaireCreatedEvent(
        String id , String nom ,
        String prenom , String RIB ,
        PersonType type ) {
}