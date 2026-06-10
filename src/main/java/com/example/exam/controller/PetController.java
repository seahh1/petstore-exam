package com.example.exam.controller;

import com.example.exam.model.Pet;
import com.example.exam.model.PetCreateRequest;
import com.example.exam.model.PetCreateResponse;
import com.example.exam.service.PetService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pet")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping("/{petId}")
    public Pet getPet(@PathVariable Long petId) {
        return petService.getPet(petId);
    }

    @PostMapping
    public PetCreateResponse createPet(@RequestBody PetCreateRequest request) {
        return petService.createPet(request);
    }
}
