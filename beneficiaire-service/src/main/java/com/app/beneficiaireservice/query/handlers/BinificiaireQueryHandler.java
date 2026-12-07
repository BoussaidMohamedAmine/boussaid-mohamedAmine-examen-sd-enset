package com.app.beneficiaireservice.query.handlers;

import com.app.beneficiaireservice.commonapi.queries.GetAllBenificiaireQuery;
import com.app.beneficiaireservice.query.entities.Benificiaire;
import com.app.beneficiaireservice.query.repositories.BenificiaireRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
public class BinificiaireQueryHandler {

    private final BenificiaireRepository benificiaireRepository;

    public BinificiaireQueryHandler(BenificiaireRepository benificiaireRepository) {
        this.benificiaireRepository = benificiaireRepository;
    }

    @QueryHandler
    public Benificiaire[] on(GetAllBenificiaireQuery query) {
        return benificiaireRepository.findAll().toArray(Benificiaire[]::new);
    }
}
