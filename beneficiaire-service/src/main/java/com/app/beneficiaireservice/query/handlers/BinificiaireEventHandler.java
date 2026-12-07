package com.app.beneficiaireservice.query.handlers;

import com.app.beneficiaireservice.commonapi.events.BenificiaireCreatedEvent;
import com.app.beneficiaireservice.query.entities.Benificiaire;
import com.app.beneficiaireservice.query.repositories.BenificiaireRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@Transactional
@Slf4j
public class BinificiaireEventHandler {

    private final BenificiaireRepository benificiaireRepository;

    public BinificiaireEventHandler(BenificiaireRepository benificiaireRepository) {
        this.benificiaireRepository = benificiaireRepository;
    }

    @EventHandler
    public void on(BenificiaireCreatedEvent event) {
        log.info("Projection <- BenificiaireCreatedEvent {}", event.id());

        benificiaireRepository.save(Benificiaire.builder()
                .id(event.id())
                .nom(event.nom())
                .prenom(event.prenom())
                .RIB(event.RIB())
                .type(event.type())
                .build());
    }
}
