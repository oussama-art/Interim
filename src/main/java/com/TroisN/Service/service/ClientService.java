package com.TroisN.Service.service;

import ch.qos.logback.core.net.server.Client;
import com.TroisN.Service.dto.client.ClientCreateRequest;
import com.TroisN.Service.dto.client.ClientPatchRequest;
import com.TroisN.Service.dto.client.ClientResponse;
import com.TroisN.Service.entity.ClientCompany;
import com.TroisN.Service.enums.RoleType;
import com.TroisN.Service.mapper.ClientMapper;
import com.TroisN.Service.repository.ClientRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final PasswordEncoder passwordEncoder;

    public ClientService(ClientRepository clientRepository,PasswordEncoder passwordEncoder){
        this.clientRepository = clientRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Page<ClientResponse> getAllClients(int page, int size){
        Pageable pageable = PageRequest.of(page,size);

        return clientRepository.findAll(pageable)
                .map(ClientMapper::toResponseDto);
    }

    //Create new client
    public ClientResponse createClient(
            ClientCreateRequest dto
    ) throws IOException{

        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new IllegalArgumentException("Les mots de passe ne correspondent pas");
        }
        ClientCompany clientCompany = new ClientCompany();

        clientCompany.setFirstName(dto.getFirstName());
        clientCompany.setLastName(dto.getLastName());
        clientCompany.setPhoneNumber(dto.getPhoneNumber());
        clientCompany.setEmailAddress(dto.getEmailAddress());
        clientCompany.setExperienceYear(dto.getExperienceYear());
        clientCompany.setPassword(passwordEncoder.encode(dto.getPassword()));
        clientCompany.setDescription(dto.getDescription());
        clientCompany.setTitle(dto.getTitle());
        clientCompany.setSector(dto.getSector());
        clientCompany.setNbEmployee(dto.getNbEmployee());

        clientCompany.setRole(RoleType.CLIENT_COMPANY);

        ClientCompany saved = clientRepository.save(clientCompany);
        return ClientMapper.toResponseDto(saved);

    }

    public ClientResponse getClientsDetails(Long id){
        ClientCompany clientCompany = clientRepository.findById(id)
                .orElseThrow(() ->
                                new EntityNotFoundException("Client non trouvé avec l'ID " + id)
                                        );

        return ClientMapper.toResponseDto(clientCompany);
    }

    //delete a client
    public void deleteClient(Long id){
        if(!clientRepository.existsById(id)){
            throw new EntityNotFoundException("Client introuvable avec id : " + id);
        }
        clientRepository.deleteById(id);
    }


    public ClientResponse patchClient(ClientPatchRequest dto,Long id){

        ClientCompany clientCompany = clientRepository.findById(id)
                .orElseThrow(() ->
                            new EntityNotFoundException("Client non trouvé avec id :"+id)
                        );

        if (dto.getEmailAddress() != null)
            clientCompany.setEmailAddress(dto.getEmailAddress());

        if (dto.getPhoneNumber() != null)
            clientCompany.setPhoneNumber(dto.getPhoneNumber());

        if (dto.getExperienceYear() != null)
            clientCompany.setExperienceYear(dto.getExperienceYear());

        if(dto.getDescription() != null){
            clientCompany.setDescription(dto.getDescription());
        }

        if(dto.getTitle() != null){
            clientCompany.setTitle(dto.getTitle());
        }

        if(dto.getSector() != null){
            clientCompany.setSector(dto.getSector());
        }

        if(dto.getNbEmployee() != null){
            clientCompany.setNbEmployee(dto.getNbEmployee());
        }

        ClientCompany updated = clientRepository.save(clientCompany);
        return ClientMapper.toResponseDto(updated);

    }


}
