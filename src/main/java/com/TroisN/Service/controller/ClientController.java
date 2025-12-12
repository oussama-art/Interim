package com.TroisN.Service.controller;


import com.TroisN.Service.dto.client.ClientCreateRequest;
import com.TroisN.Service.dto.client.ClientPatchRequest;
import com.TroisN.Service.dto.client.ClientResponse;
import com.TroisN.Service.dto.demande.DemandeResponse;
import com.TroisN.Service.service.ClientService;
import com.TroisN.Service.service.DemandeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService clientService;
    private final DemandeService demandeService;

    public ClientController(ClientService clientService,DemandeService demandeService){
        this.clientService = clientService;
        this.demandeService = demandeService;
    }

    @GetMapping("/page")
    public Page<ClientResponse> getAllClients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size)
    {
    return clientService.getAllClients(page,size);
    }

    @PostMapping
    public ClientResponse createCandidate(
            @Valid @ModelAttribute ClientCreateRequest dto
    ) throws IOException {
        return clientService.createClient(dto);
    }

    @GetMapping("/{id}")
    public ClientResponse getClientDetails(@PathVariable Long id){
        return clientService.getClientsDetails(id);
    }

    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id){
        clientService.deleteClient(id);
    }

    @PatchMapping("/{id}")
    public ClientResponse updateClientInfo(@PathVariable Long id, @Valid @RequestBody ClientPatchRequest dto){
        return clientService.patchClient(dto, id);
    }


    @GetMapping("/{clientId}/demandes")
    public Page<DemandeResponse> getDemandesByClient(
            @PathVariable Long clientId,
            Pageable pageable
    ) {
        return demandeService.getDemandesByClient(clientId, pageable);
    }







}
