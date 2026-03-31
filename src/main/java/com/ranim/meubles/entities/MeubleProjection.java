package com.ranim.meubles.entities;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "nomMeuble", types = { Meuble.class })
public interface MeubleProjection {
    public String getNommeuble();
}