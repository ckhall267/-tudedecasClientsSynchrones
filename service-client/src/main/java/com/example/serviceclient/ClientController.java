package com.example.serviceclient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
public class ClientController {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private CarFeignClient carFeignClient;

    @Autowired
    private WebClient.Builder webClientBuilder;

    @GetMapping("/api/clients/{id}/car/rest")
    public Object getCarRest(@PathVariable Long id) {
        // Calling Service Voiture via RestTemplate
        return restTemplate.getForObject("http://service-voiture/api/cars/byClient/" + id, Object.class);
    }

    @GetMapping("/api/clients/{id}/car/feign")
    public Object getCarFeign(@PathVariable Long id) {
        // Calling Service Voiture via Feign
        return carFeignClient.getCarByClient(id);
    }

    @GetMapping("/api/clients/{id}/car/webclient")
    public Object getCarWebClient(@PathVariable Long id) {
        // Calling Service Voiture via WebClient (Sync)
        return webClientBuilder.build()
                .get()
                .uri("http://service-voiture/api/cars/byClient/" + id)
                .retrieve()
                .bodyToMono(Object.class)
                .block();
    }
}
