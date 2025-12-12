package com.TroisN.Service.service;

import com.TroisN.Service.dto.admin.AdminCreateRequest;
import com.TroisN.Service.dto.admin.AdminPatchRequest;
import com.TroisN.Service.dto.admin.AdminResponse;
import com.TroisN.Service.entity.Admin;
import com.TroisN.Service.enums.RoleType;
import com.TroisN.Service.mapper.AdminMapper;
import com.TroisN.Service.repository.AdminRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(AdminRepository adminRepository,PasswordEncoder passwordEncoder){
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Page<AdminResponse> getAllAdmins(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return adminRepository.findAll(pageable)
                .map(AdminMapper::toResponseDTO);
    }


    public AdminResponse createAdmin(
            AdminCreateRequest dto
    ) throws IOException {

        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new IllegalArgumentException("Les mots de passe ne correspondent pas");
        }
        Admin admin = new Admin();

        admin.setFirstName(dto.getFirstName());
        admin.setLastName(dto.getLastName());
        admin.setPhoneNumber(dto.getPhoneNumber());
        admin.setEmailAddress(dto.getEmailAddress());
        admin.setExperienceYear(dto.getExperienceYear());
        admin.setPassword(passwordEncoder.encode(dto.getPassword()));

        admin.setAdminLevel(dto.getAdminLevel());

        admin.setRole(RoleType.ADMIN);

        Admin saved = adminRepository.save(admin);
        return AdminMapper.toResponseDTO(saved);

    }

    public AdminResponse getAdminDetails(Long id){
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Client non trouvé avec l'ID " + id)
                );

        return AdminMapper.toResponseDTO(admin);
    }

    public void deleteAdmin(Long id){
        if(!adminRepository.existsById(id)){
            throw new EntityNotFoundException("Client introuvable avec id : " + id);
        }
        adminRepository.deleteById(id);
    }

    public AdminResponse patchAdmin(AdminPatchRequest dto, Long id){

        Admin admin = adminRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Client non trouvé avec id :"+id)
                );
        if (dto.getFirstName() != null)
            admin.setFirstName(dto.getFirstName());

        if (dto.getLastName() != null)
            admin.setLastName(dto.getLastName());

        if (dto.getEmailAddress() != null)
            admin.setEmailAddress(dto.getEmailAddress());

        if (dto.getPhoneNumber() != null)
            admin.setPhoneNumber(dto.getPhoneNumber());

        if (dto.getExperienceYear() != null)
            admin.setExperienceYear(dto.getExperienceYear());

        if(dto.getAdminLevel() != null )
            admin.setAdminLevel(dto.getAdminLevel());

        Admin updated = adminRepository.save(admin);
        return AdminMapper.toResponseDTO(updated);

    }






}
