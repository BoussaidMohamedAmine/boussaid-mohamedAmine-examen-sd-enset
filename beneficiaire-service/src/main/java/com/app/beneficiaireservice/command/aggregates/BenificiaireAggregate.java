package com.app.beneficiaireservice.command.aggregates;

import com.app.beneficiaireservice.commonapi.commands.CreateBenificiaireCommand;
import com.app.beneficiaireservice.commonapi.enums.PersonType;
import com.app.beneficiaireservice.commonapi.events.BenificiaireCreatedEvent;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
@Getter
@Setter
public class BenificiaireAggregate {
    @AggregateIdentifier
    private String id;
    private String nom;
    private String prenom;
    private String RIB ;
    private PersonType type ;

    public BenificiaireAggregate() {

    }

    @CommandHandler
    public BenificiaireAggregate(CreateBenificiaireCommand command){
        log.info("CreateBenificiaire Command Received");
        if (command.getNom() == null || command.getNom().isBlank())
            throw new IllegalArgumentException("Le nom du client est obligatoire");
        if (command.getPrenom() == null || command.getPrenom().isBlank())
            throw new IllegalArgumentException("Le prenom du client est obligatoire");
        if (command.getRIB() == null || command.getRIB().isBlank())
            throw new IllegalArgumentException("Le RIB du client est obligatoire");
        AggregateLifecycle.apply(new BenificiaireCreatedEvent(
                command.getId(),
                command.getNom(),
                command.getPrenom(),
                command.getRIB(),
                command.getType()
        ));
    }

    @EventSourcingHandler
    public void on(BenificiaireCreatedEvent event) {
        this.id = event.id();
        this.nom = event.nom();
        this.prenom = event.prenom();
        this.RIB = event.RIB();
        this.type = event.type();
    }
}
