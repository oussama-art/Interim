package com.TroisN.Service.controller;

import com.TroisN.Service.dto.demande.DemandeRequest;
import com.TroisN.Service.dto.demande.DemandeResponse;
import com.TroisN.Service.service.DemandeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/demandes")
public class DemandeController {

    private final DemandeService demandeService;

    public DemandeController(DemandeService demandeService) {
        this.demandeService = demandeService;
    }

    @PostMapping("/{clientId}")
    public DemandeResponse createDemande(
            @PathVariable Long clientId,
            @Valid @RequestBody DemandeRequest request
    ) {
        return demandeService.createDemande(clientId, request);
    }

    @GetMapping
    public Page<DemandeResponse> getAllDemandes(Pageable pageable) {
        return demandeService.getAllDemandes(pageable);
    }

    @GetMapping("/{id}")
    public DemandeResponse getDemandeById(@PathVariable Long id) {
        return demandeService.getDemandeById(id);
    }
}
