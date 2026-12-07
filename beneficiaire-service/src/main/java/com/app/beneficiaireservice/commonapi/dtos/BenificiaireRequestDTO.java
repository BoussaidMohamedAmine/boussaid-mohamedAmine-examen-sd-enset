package com.app.beneficiaireservice.commonapi.dtos;

import com.app.beneficiaireservice.commonapi.enums.PersonType;

public record BenificiaireRequestDTO(String nom , String prenom , PersonType type ) {
}
