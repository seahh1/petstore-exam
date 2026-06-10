package com.example.exam.client;

import com.example.exam.model.Pet;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PetstoreClient {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String baseUrl = "https://petstore.swagger.io/v2";

    public Pet getPetById(Long petId) {
        String url = baseUrl + "/pet/" + petId;
        return restTemplate.getForObject(url, Pet.class);
    }
}
