package com.TroisN.Service.service;

import com.TroisN.Service.dto.candidate.CandidateCreateRequest;
import com.TroisN.Service.dto.candidate.CandidatePatchRequest;
import com.TroisN.Service.dto.candidate.CandidateResponse;
import com.TroisN.Service.entity.Candidate;
import com.TroisN.Service.enums.RoleType;
import com.TroisN.Service.mapper.CandidateMapper;
import com.TroisN.Service.repository.CandidateRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;
    private final PasswordEncoder passwordEncoder;

    public CandidateService(CandidateRepository candidateRepository,
                            PasswordEncoder passwordEncoder) {
        this.candidateRepository = candidateRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public Page<CandidateResponse> getAllCandidates(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return candidateRepository.findAll(pageable)
                .map(CandidateMapper::toResponseDTO);
    }

    public CandidateResponse createCandidate(CandidateCreateRequest dto, MultipartFile cvFile) throws IOException {
        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new IllegalArgumentException("Les mots de passe ne correspondent pas");
        }

        Candidate candidate = new Candidate();

        candidate.setFirstName(dto.getFirstName());
        candidate.setLastName(dto.getLastName());
        candidate.setPhoneNumber(dto.getPhoneNumber());
        candidate.setEmailAddress(dto.getEmailAddress());
        candidate.setExperienceYear(dto.getExperienceYear());
        candidate.setPassword(passwordEncoder.encode(dto.getPassword()));
        candidate.setSkills(dto.getSkills());
        candidate.setProfessional(dto.getProfessional());
        candidate.setCin(dto.getCin());
        candidate.setCssNumber(dto.getCssNumber());


        candidate.setRole(RoleType.CANDIDATE);


        if (cvFile != null && !cvFile.isEmpty()) {

            if (!"application/pdf".equalsIgnoreCase(cvFile.getContentType())) {
                throw new RuntimeException("Seuls les fichiers PDF sont autorisés");
            }

            Path uploadPath = Paths.get(System.getProperty("user.dir"), "uploads", "cv");

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String fileName = UUID.randomUUID() + "_" + cvFile.getOriginalFilename();
            Path filePath = uploadPath.resolve(fileName);

            Files.write(filePath, cvFile.getBytes());
            candidate.setCvPath(filePath.toString());
        } else {
            candidate.setCvPath(null);
        }

        Candidate saved = candidateRepository.save(candidate);
        return CandidateMapper.toResponseDTO(saved);
    }


    public CandidateResponse getCandidateDetails(Long id) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Candidat non trouvé avec l'ID " + id)
                );

        return CandidateMapper.toResponseDTO(candidate);
    }


    public void deleteCandidate(Long id) {
        if (!candidateRepository.existsById(id)) {
            throw new EntityNotFoundException("Candidat introuvable avec id : " + id);
        }
        candidateRepository.deleteById(id);
    }


    public CandidateResponse patchCandidate(Long id, CandidatePatchRequest dto) {

        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Candidat introuvable"));

        if (dto.getFirstName() != null)
            candidate.setFirstName(dto.getFirstName());

        if (dto.getLastName() != null)
            candidate.setLastName(dto.getLastName());

        if (dto.getEmailAddress() != null)
            candidate.setEmailAddress(dto.getEmailAddress());

        if (dto.getPhoneNumber() != null)
            candidate.setPhoneNumber(dto.getPhoneNumber());

        if (dto.getExperienceYear() != null)
            candidate.setExperienceYear(dto.getExperienceYear());

        if (dto.getSkills() != null)
            candidate.setSkills(dto.getSkills());

        if (dto.getProfessional() != null)
            candidate.setProfessional(dto.getProfessional());

        if (dto.getCin() != null)
            candidate.setCin(dto.getCin());

        if (dto.getCssNumber() != null)
            candidate.setCssNumber(dto.getCssNumber());

        Candidate updated = candidateRepository.save(candidate);
        return CandidateMapper.toResponseDTO(updated);
    }


    public CandidateResponse updateCandidateCv(Long id, MultipartFile cvFile) throws IOException {

        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Candidat introuvable"));

        if (cvFile == null || cvFile.isEmpty()) {
            throw new RuntimeException("Fichier PDF obligatoire");
        }

        if (!"application/pdf".equalsIgnoreCase(cvFile.getContentType())) {
            throw new RuntimeException("Seuls les fichiers PDF sont autorisés");
        }

        Path uploadPath = Paths.get(System.getProperty("user.dir"), "uploads", "cv");

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }


        if (candidate.getCvPath() != null) {
            Files.deleteIfExists(Paths.get(candidate.getCvPath()));
        }

        String fileName = UUID.randomUUID() + "_" + cvFile.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);

        Files.write(filePath, cvFile.getBytes());

        candidate.setCvPath(filePath.toString());
        Candidate updated = candidateRepository.save(candidate);

        return CandidateMapper.toResponseDTO(updated);
    }

}
