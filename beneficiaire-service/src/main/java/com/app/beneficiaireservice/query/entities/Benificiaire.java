package com.app.beneficiaireservice.query.entities;

import com.app.beneficiaireservice.commonapi.enums.PersonType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Benificiaire {
    @Id
    private String id;
    private String nom;
    private String prenom;
    private String RIB ;
    private PersonType type ;
}
