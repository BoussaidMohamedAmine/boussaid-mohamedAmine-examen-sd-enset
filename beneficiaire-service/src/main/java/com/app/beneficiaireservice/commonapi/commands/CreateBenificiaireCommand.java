package com.app.beneficiaireservice.commonapi.commands;

import com.app.beneficiaireservice.commonapi.enums.PersonType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
@Getter
@AllArgsConstructor
public class CreateBenificiaireCommand {

    @TargetAggregateIdentifier
    private String id;
    private String nom;
    private String prenom;
    private String RIB ;
    private PersonType type ;
}
