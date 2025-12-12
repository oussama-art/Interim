package com.TroisN.Service.service;

import com.TroisN.Service.dto.demande.DemandeRequest;
import com.TroisN.Service.dto.demande.DemandeResponse;
import com.TroisN.Service.entity.ClientCompany;
import com.TroisN.Service.entity.Demande;
import com.TroisN.Service.mapper.DemandeMapper;
import com.TroisN.Service.repository.ClientRepository;
import com.TroisN.Service.repository.DemandeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DemandeService {

    private final DemandeRepository demandeRepository;
    private final ClientRepository clientRepository;


    public DemandeResponse createDemande(Long clientId, DemandeRequest request) {

        ClientCompany client = clientRepository.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable avec ID = " + clientId));

        // Convert DTO → Entity
        Demande demande = DemandeMapper.toDemandeEntity(request);
        demande.setClient(client);
        Demande saved = demandeRepository.save(demande);
        return DemandeMapper.toDemandeResponse(saved);
    }


    public Page<DemandeResponse> getAllDemandes(Pageable pageable) {
        return demandeRepository.findAll(pageable)
                .map(DemandeMapper::toDemandeResponse);
    }


    public Page<DemandeResponse> getDemandesByClient(Long clientId, Pageable pageable) {


        if (!clientRepository.existsById(clientId)) {
            throw new IllegalArgumentException("Client introuvable avec ID = " + clientId);
        }

        return demandeRepository.findByClientId(clientId, pageable)
                .map(DemandeMapper::toDemandeResponse);
    }


    public DemandeResponse getDemandeById(Long demandeId) {

        Demande demande = demandeRepository.findById(demandeId)
                .orElseThrow(() -> new IllegalArgumentException("Demande introuvable avec ID = " + demandeId));

        return DemandeMapper.toDemandeResponse(demande);
    }


    public void deleteDemande(Long demandeId) {
        if (!demandeRepository.existsById(demandeId)) {
            throw new IllegalArgumentException("Demande introuvable avec ID = " + demandeId);
        }

        demandeRepository.deleteById(demandeId);
    }
}
