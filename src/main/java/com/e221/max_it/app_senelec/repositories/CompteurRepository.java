package com.e221.max_it.app_senelec.repositories;

import com.e221.max_it.app_senelec.entities.Compteur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CompteurRepository extends JpaRepository<Compteur,Long> {
    Optional<Compteur> findByNumero(String numero);
}
