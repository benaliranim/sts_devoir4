package com.ranim.meubles;

import java.util.Date;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import com.ranim.meubles.entities.Categorie;
import com.ranim.meubles.entities.Meuble;
import com.ranim.meubles.repos.CategorieRepository;
import com.ranim.meubles.repos.MeubleRepository;
import com.ranim.meubles.service.MeubleService;

@SpringBootTest
class MeublesApplicationTests {

    @Autowired
    private MeubleRepository meubleRepository;
    @Autowired
    private MeubleService meubleService;
    @Autowired
    private CategorieRepository categorieRepository;   // ← ADD THIS

    @Test
    public void testCreateCategories() {              
        categorieRepository.save(new Categorie(null, "Salon", "Meubles de salon", null));
        categorieRepository.save(new Categorie(null, "Chambre", "Meubles de chambre", null));
        categorieRepository.save(new Categorie(null, "Cuisine", "Meubles de cuisine", null));
    }

    @Test
    public void testCreateMeuble() {
        Meuble meub = new Meuble("Armoire 3 portes", 850.0, new Date());
        meubleRepository.save(meub);
    }
    @Test
    public void testFindMeuble() {
        Meuble m = meubleRepository.findById(1L).get();
        System.out.println(m);
    }
    @Test
    public void testUpdateMeuble() {
        Meuble m = meubleRepository.findById(1L).get();
        m.setPrixmeuble(1000.0);
        meubleRepository.save(m);
        System.out.println(m);
    }
    @Test
    public void testDeleteMeuble() {
        meubleRepository.deleteById(1L);
    }
    @Test
    public void testFindAllMeubles() {
        List<Meuble> meubs = meubleRepository.findAll();
        for (Meuble m : meubs)
            System.out.println(m);
    }
    @Test
    public void testFindByNomMeubleContains() {
        Page<Meuble> meubs = meubleService.getAllMeublesParPage(0, 2);
        System.out.println(meubs.getSize());
        System.out.println(meubs.getTotalElements());
        System.out.println(meubs.getTotalPages());
        meubs.getContent().forEach(m -> System.out.println(m.toString()));
    }
    @Test
    public void testFindByNomMeuble() {
        List<Meuble> meubs = meubleRepository.findByNommeuble("Armoire 3 portes");
        for (Meuble m : meubs)
            System.out.println(m);
    }
    @Test
    public void testFindByNomMeubleContainsKeyword() {
        List<Meuble> meubs = meubleRepository.findByNommeubleContains("table");
        for (Meuble m : meubs)
            System.out.println(m);
    }
    @Test
    public void testFindByNomPrix() {
        List<Meuble> meubs = meubleRepository.findByNomPrix("table", 100.0);
        for (Meuble m : meubs)
            System.out.println(m);
    }
    @Test
    public void testFindByCategorie() {
        Categorie cat = new Categorie();
        cat.setIdCat(1L);
        List<Meuble> meubs = meubleRepository.findByCategorie(cat);
        for (Meuble m : meubs)
            System.out.println(m);
    }
    @Test
    public void testFindByCategorieIdCat() {
        List<Meuble> meubs = meubleRepository.findByCategorieIdCat(1L);
        for (Meuble m : meubs)
            System.out.println(m);
    }
    @Test
    public void testFindByOrderByNommeubleAsc() {
        List<Meuble> meubs = meubleRepository.findByOrderByNommeubleAsc();
        for (Meuble m : meubs)
            System.out.println(m);
    }
    @Test
    public void testTrierMeublesNomPrix() {
        List<Meuble> meubs = meubleRepository.trierMeublesNomPrix();
        for (Meuble m : meubs)
            System.out.println(m);
    }
}