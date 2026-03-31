package com.ranim.meubles.entities;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Categorie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCat;
    private String nomCat;
    private String descriptionCat;

    @JsonIgnore
    @OneToMany(mappedBy = "categorie")
    private List<Meuble> meubles;

    public Categorie() {}

    public Categorie(Long idCat, String nomCat, String descriptionCat, List<Meuble> meubles) {
        this.idCat = idCat;
        this.nomCat = nomCat;
        this.descriptionCat = descriptionCat;
        this.meubles = meubles;
    }

    public Long getIdCat() { return idCat; }
    public void setIdCat(Long idCat) { this.idCat = idCat; }

    public String getNomCat() { return nomCat; }
    public void setNomCat(String nomCat) { this.nomCat = nomCat; }

    public String getDescriptionCat() { return descriptionCat; }
    public void setDescriptionCat(String descriptionCat) { this.descriptionCat = descriptionCat; }

    public List<Meuble> getMeubles() { return meubles; }
    public void setMeubles(List<Meuble> meubles) { this.meubles = meubles; }

    @Override
    public String toString() {
        return "Categorie [idCat=" + idCat + ", nomCat=" + nomCat + 
               ", descriptionCat=" + descriptionCat + "]";
    }
}