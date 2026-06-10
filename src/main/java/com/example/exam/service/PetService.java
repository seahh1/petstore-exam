package com.example.exam.service;

import com.example.exam.client.PetstoreClient;
import com.example.exam.model.Pet;
import com.example.exam.model.PetCreateRequest;
import com.example.exam.model.PetCreateResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PetService {

    private final PetstoreClient petstoreClient;

    public PetService(PetstoreClient petstoreClient) {
        this.petstoreClient = petstoreClient;
    }

    public Pet getPet(Long petId) {
        Pet pet = petstoreClient.getPetById(petId);
        System.out.println("Pet obtenido: " + pet);
        return pet;
    }

    public PetCreateResponse createPet(PetCreateRequest request) {
        PetCreateResponse response = new PetCreateResponse(
                UUID.randomUUID().toString(),
                LocalDateTime.now(),
                request.status(),
                request.name()
        );
        System.out.println("Pet creado: " + response);
        return response;
    }
}
