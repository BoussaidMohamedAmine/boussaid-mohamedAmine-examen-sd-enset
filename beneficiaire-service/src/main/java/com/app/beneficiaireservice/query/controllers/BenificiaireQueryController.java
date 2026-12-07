package com.app.beneficiaireservice.query.controllers;

import com.app.beneficiaireservice.commonapi.queries.GetAllBenificiaireQuery;
import com.app.beneficiaireservice.query.entities.Benificiaire;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/Benificiaires")
public class BenificiaireQueryController {


    private final QueryGateway queryGateway;

    public BenificiaireQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public CompletableFuture<Benificiaire[]> all() {
        return queryGateway.query(
                new GetAllBenificiaireQuery(), ResponseTypes.instanceOf(Benificiaire[].class));
    }
}