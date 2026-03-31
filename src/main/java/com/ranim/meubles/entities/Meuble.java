package com.ranim.meubles.entities;

import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

@Entity
public class Meuble {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idmeuble;

    @NotNull
    @Size(min = 4, max = 20)
    private String nommeuble;

    @Min(value = 10)
    @Max(value = 100000)
    private Double prixmeuble;

    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent
    private Date dateCreation;

    @ManyToOne
    private Categorie categorie;

    public Meuble() {
        super();
    }

    public Meuble(String nommeuble, Double i, Date dateCreation) {
        super();
        this.nommeuble = nommeuble;
        this.prixmeuble = i;
        this.dateCreation = dateCreation;
    }

    public Long getIdmeuble() { return idmeuble; }
    public void setIdmeuble(Long idmeuble) { this.idmeuble = idmeuble; }

    public String getNommeuble() { return nommeuble; }
    public void setNommeuble(String nommeuble) { this.nommeuble = nommeuble; }

    public Double getPrixmeuble() { return prixmeuble; }
    public void setPrixmeuble(Double prixmeuble) { this.prixmeuble = prixmeuble; }

    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }

    public Categorie getCategorie() { return categorie; }
    public void setCategorie(Categorie categorie) { this.categorie = categorie; }

    @Override
    public String toString() {
        return "Meuble [idmeuble=" + idmeuble + ", nommeuble=" + nommeuble +
               ", prixmeuble=" + prixmeuble + ", dateCreation=" + dateCreation + "]";
    }
}