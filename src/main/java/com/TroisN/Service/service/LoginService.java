package com.TroisN.Service.service;

import com.TroisN.Service.dto.BaseUserResponse;
import com.TroisN.Service.dto.admin.AdminResponse;
import com.TroisN.Service.dto.candidate.CandidateResponse;
import com.TroisN.Service.dto.client.ClientResponse;
import com.TroisN.Service.dto.user.LoginRequest;
import com.TroisN.Service.dto.user.LoginResponse;
import com.TroisN.Service.entity.Admin;
import com.TroisN.Service.entity.Candidate;
import com.TroisN.Service.entity.ClientCompany;
import com.TroisN.Service.entity.User;
import com.TroisN.Service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
public class LoginService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmailAddress(request.getEmailAddress())
                .orElse(null);

        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Email ou mot de passe incorrect.");
        }

        BaseUserResponse userDetails;

        if (user instanceof Candidate c) {
            userDetails = mapCandidate(c);
        }
        else if (user instanceof ClientCompany c) {
            userDetails = mapClient(c);
        }
        else if (user instanceof Admin a) {
            userDetails = mapAdmin(a);
        }
        else {
            throw new IllegalArgumentException("Type d'utilisateur inconnu.");
        }

        return new LoginResponse(
                user.getRole().name(),
                userDetails
        );
    }

    private CandidateResponse mapCandidate(Candidate c) {
        return new CandidateResponse(
                c.getId(),
                c.getFirstName(),
                c.getLastName(),
                c.getPhoneNumber(),
                c.getEmailAddress(),
                c.getExperienceYear(),
                c.getSkills(),
                c.getProfessional(),
                c.getCin(),
                c.getCssNumber(),
                c.getCvPath()
        );
    }

    private ClientResponse mapClient(ClientCompany c) {
        return new ClientResponse(
                c.getId(),
                c.getFirstName(),
                c.getLastName(),
                c.getPhoneNumber(),
                c.getEmailAddress(),
                c.getExperienceYear(),
                c.getTitle(),
                c.getDescription(),
                c.getSector(),
                c.getNbEmployee()
        );
    }

    private AdminResponse mapAdmin(Admin a) {
        return new AdminResponse(
                a.getId(),
                a.getFirstName(),
                a.getLastName(),
                a.getPhoneNumber(),
                a.getEmailAddress(),
                a.getExperienceYear(),
                a.getAdminLevel()
        );
    }

}
