package com.example.servicecar.web;

import com.example.servicecar.services.ClientApi;
import org.springframework.web.bind.annotation.*;
import com.example.servicecar.entities.Client;

@RestController
@RequestMapping("/api/test")
public class TestController {
    private final ClientApi clientApi;

    public TestController(ClientApi apiClient) {
        this.clientApi = apiClient;
    }

    @GetMapping("/test-client/{clientId}")
    public Client getClientInfo(@PathVariable(name = "clientId") Long id) {
        // Test de récupération client via WebClient
        return clientApi.findClientById(id);
    }
}