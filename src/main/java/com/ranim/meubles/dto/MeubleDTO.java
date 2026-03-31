package com.ranim.meubles.dto;

import java.util.Date;

public class MeubleDTO {
    private Long idmeuble;
    private String nommeuble;
    private Double prixmeuble;
    private Date dateCreation;
    private String nomCat;

    public MeubleDTO() {}

    public MeubleDTO(Long idmeuble, String nommeuble, Double prixmeuble, Date dateCreation, String nomCat) {
        this.idmeuble = idmeuble;
        this.nommeuble = nommeuble;
        this.prixmeuble = prixmeuble;
        this.dateCreation = dateCreation;
        this.nomCat = nomCat;
    }

    public Long getIdmeuble() { return idmeuble; }
    public void setIdmeuble(Long idmeuble) { this.idmeuble = idmeuble; }

    public String getNommeuble() { return nommeuble; }
    public void setNommeuble(String nommeuble) { this.nommeuble = nommeuble; }

    public Double getPrixmeuble() { return prixmeuble; }
    public void setPrixmeuble(Double prixmeuble) { this.prixmeuble = prixmeuble; }

    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }

    public String getNomCat() { return nomCat; }
    public void setNomCat(String nomCat) { this.nomCat = nomCat; }
}