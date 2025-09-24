package com.e221.max_it.app_senelec.services;

import com.e221.max_it.app_senelec.dto.request.AchatRequestDTO;
import com.e221.max_it.app_senelec.entities.Achat;
import com.e221.max_it.app_senelec.entities.Compteur;
import com.e221.max_it.app_senelec.repositories.AchatRepository;
import com.e221.max_it.app_senelec.repositories.CompteurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AchatService {

    private final CompteurRepository compteurRepository;
    private final AchatRepository achatRepository;

    public Achat createAchat(AchatRequestDTO dto) {
        Compteur compteur = compteurRepository.findByNumero(dto.getNumero())
                .orElseThrow(() -> new RuntimeException("Compte non trouvé"));

        Achat achat = new Achat();
        achat.setReference("REF-" + UUID.randomUUID());
        achat.setNmbreKwt(dto.getMontant() / 100); // simple conversion
        achat.setDate(LocalDate.now());
        achat.setTelephone(dto.getNumero());
        achat.setMontant(dto.getMontant());
        achat.setCompteur(compteur);

        return achatRepository.save(achat);
    }
}

