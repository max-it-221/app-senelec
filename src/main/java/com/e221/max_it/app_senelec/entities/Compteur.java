package com.e221.max_it.app_senelec.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Compteur {
    @Id
    private String numero;

    private LocalDate date;
    private String nci;

    @OneToMany(mappedBy = "compteur", cascade = CascadeType.ALL)
    private List<Achat> achats;
}
