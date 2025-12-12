package com.TroisN.Service.repository;

import com.TroisN.Service.entity.ClientCompany;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<ClientCompany, Long> {
}
