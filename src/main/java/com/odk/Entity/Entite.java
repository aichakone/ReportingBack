package com.odk.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "entite")
public class Entite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String logo;
    private String description;

    @Column(name = "date_creation") // 🔹 champ pour filtrer par date
    private java.time.LocalDate dateCreation;

    @OneToMany(mappedBy = "entite")
    @JsonIgnore
    private List<Activite> activite;

    @ManyToOne
    @JoinColumn(name = "responsable_id")
    @JsonIgnore
    private Utilisateur responsable;

    @ManyToMany
    @JoinTable(
            name = "entite_type_activite",
            joinColumns = @JoinColumn(name = "entite_id"),
            inverseJoinColumns = @JoinColumn(name = "type_activite_id")
    )
    @JsonIgnore
    private List<TypeActivite> typeActivitesIds;

    // Ajout d'un constructeur prenant un ID pour la désérialisation
    public Entite(Long id) {
        this.id = id;
    }
}
