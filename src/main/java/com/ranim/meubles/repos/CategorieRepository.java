package com.ranim.meubles.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ranim.meubles.entities.Categorie;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {
}