package com.e221.max_it.app_senelec.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
@Data
@Entity
public class Achat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;
    private double nmbreKwt;
    private LocalDate date;
    private String telephone;
    private double montant;

    @ManyToOne
    @JoinColumn(name = "compteur_numero")
    private Compteur compteur;
}

