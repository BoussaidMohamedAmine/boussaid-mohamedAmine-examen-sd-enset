package com.app.beneficiaireservice.command.controllers;

import com.app.beneficiaireservice.commonapi.commands.CreateBenificiaireCommand;
import com.app.beneficiaireservice.commonapi.dtos.BenificiaireRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/Benificiaires")
public class BenificiaireCommandController {

    private final CommandGateway commandGateway;

    public BenificiaireCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }


    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public CompletableFuture<String> create(@RequestBody BenificiaireRequestDTO request) {
        return commandGateway.send(new CreateBenificiaireCommand(
                UUID.randomUUID().toString(),
                request.nom() ,
                request.prenom(),
                UUID.randomUUID().toString(),
                request.type()
        ));
    }
}
