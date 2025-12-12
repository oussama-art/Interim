package com.TroisN.Service.repository;

import com.TroisN.Service.entity.Demande;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DemandeRepository extends JpaRepository<Demande,Long> {
    Page<Demande> findByClientId(Long clientId, Pageable pageable);
}
