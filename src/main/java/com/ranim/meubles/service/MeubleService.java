package com.ranim.meubles.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.ranim.meubles.dto.MeubleDTO;
import com.ranim.meubles.entities.Categorie;
import com.ranim.meubles.entities.Meuble;

public interface MeubleService {
    Meuble saveMeuble(Meuble m);
    Meuble updateMeuble(Meuble m);
    void deleteMeuble(Meuble m);
    void deleteMeubleById(Long id);
    Meuble getMeuble(Long id);
    List<Meuble> getAllMeubles();
    List<Meuble> findByNomMeuble(String nom);
    List<Meuble> findByNomMeubleContains(String nom);
    List<Meuble> findByNomPrix(String nom, Double prix);
    List<Meuble> findByCategorie(Categorie categorie);
    List<Meuble> findByCategorieIdCat(Long id);
    List<Meuble> findByOrderByNommeubleAsc();
    List<Meuble> trierMeublesNomPrix();
    Page<Meuble> getAllMeublesParPage(int page, int size);
    List<Categorie> getAllCategories();
    MeubleDTO convertEntityToDto(Meuble meuble);
    Meuble convertDtoToEntity(MeubleDTO meubleDTO);
    MeubleDTO saveMeubleDTO(MeubleDTO meubleDTO);
    MeubleDTO updateMeubleDTO(MeubleDTO meubleDTO);
    MeubleDTO getMeubleDTO(Long id);
    List<MeubleDTO> getAllMeublesDTO();
}