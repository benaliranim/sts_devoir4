package com.ranim.meubles.service;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.ranim.meubles.dto.MeubleDTO;
import com.ranim.meubles.entities.Categorie;
import com.ranim.meubles.entities.Meuble;
import com.ranim.meubles.repos.CategorieRepository;
import com.ranim.meubles.repos.MeubleRepository;

@Service
public class MeubleServiceImpl implements MeubleService {

    @Autowired
    MeubleRepository meubleRepository;

    @Autowired
    CategorieRepository categorieRepository;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public Meuble saveMeuble(Meuble m) { return meubleRepository.save(m); }

    @Override
    public Meuble updateMeuble(Meuble m) { return meubleRepository.save(m); }

    @Override
    public void deleteMeuble(Meuble m) { meubleRepository.delete(m); }

    @Override
    public void deleteMeubleById(Long id) { meubleRepository.deleteById(id); }

    @Override
    public Meuble getMeuble(Long id) { return meubleRepository.findById(id).get(); }

    @Override
    public List<Meuble> getAllMeubles() { return meubleRepository.findAll(); }

    @Override
    public List<Meuble> findByNomMeuble(String nom) { return meubleRepository.findByNommeuble(nom); }

    @Override
    public List<Meuble> findByNomMeubleContains(String nom) { return meubleRepository.findByNommeubleContains(nom); }

    @Override
    public List<Meuble> findByNomPrix(String nom, Double prix) { return meubleRepository.findByNomPrix(nom, prix); }

    @Override
    public List<Meuble> findByCategorie(Categorie categorie) { return meubleRepository.findByCategorie(categorie); }

    @Override
    public List<Meuble> findByCategorieIdCat(Long id) { return meubleRepository.findByCategorieIdCat(id); }

    @Override
    public List<Meuble> findByOrderByNommeubleAsc() { return meubleRepository.findByOrderByNommeubleAsc(); }

    @Override
    public List<Meuble> trierMeublesNomPrix() { return meubleRepository.trierMeublesNomPrix(); }

    @Override
    public Page<Meuble> getAllMeublesParPage(int page, int size) {
        return meubleRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public List<Categorie> getAllCategories() { return categorieRepository.findAll(); }

    @Override
    public MeubleDTO convertEntityToDto(Meuble meuble) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        return modelMapper.map(meuble, MeubleDTO.class);
    }

    @Override
    public Meuble convertDtoToEntity(MeubleDTO meubleDTO) {
        return modelMapper.map(meubleDTO, Meuble.class);
    }

    @Override
    public MeubleDTO saveMeubleDTO(MeubleDTO meubleDTO) {
        return convertEntityToDto(meubleRepository.save(convertDtoToEntity(meubleDTO)));
    }

    @Override
    public MeubleDTO updateMeubleDTO(MeubleDTO meubleDTO) {
        return convertEntityToDto(meubleRepository.save(convertDtoToEntity(meubleDTO)));
    }

    @Override
    public MeubleDTO getMeubleDTO(Long id) {
        return convertEntityToDto(meubleRepository.findById(id).get());
    }

    @Override
    public List<MeubleDTO> getAllMeublesDTO() {
        return meubleRepository.findAll().stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }
}