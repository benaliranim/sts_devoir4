package com.ranim.meubles.repos;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import com.ranim.meubles.entities.Categorie;
import com.ranim.meubles.entities.Meuble;

@RepositoryRestResource(path = "rest")
public interface MeubleRepository extends JpaRepository<Meuble, Long> {

    List<Meuble> findByNommeuble(String nom);
    List<Meuble> findByNommeubleContains(String nom);

    @Query("select m from Meuble m where m.nommeuble like %:nom and m.prixmeuble > :prix")
    List<Meuble> findByNomPrix(@Param("nom") String nom, @Param("prix") Double prix);

    @Query("select m from Meuble m where m.categorie = ?1")
    List<Meuble> findByCategorie(Categorie categorie);

    List<Meuble> findByCategorieIdCat(Long id);
    List<Meuble> findByOrderByNommeubleAsc();

    @Query("select m from Meuble m order by m.nommeuble ASC, m.prixmeuble DESC")
    List<Meuble> trierMeublesNomPrix();

    Page<Meuble> findAll(Pageable pageable);
}