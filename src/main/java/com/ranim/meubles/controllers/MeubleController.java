package com.ranim.meubles.controllers;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.ranim.meubles.entities.Categorie;
import com.ranim.meubles.entities.Meuble;
import com.ranim.meubles.service.MeubleService;
import jakarta.validation.Valid;

@Controller
public class MeubleController {

    @Autowired
    MeubleService meubleService;

    @GetMapping(value = "/")
    public String welcome() {
        return "index";
    }

    @RequestMapping("/listeMeubles")
    public String listeMeubles(ModelMap modelMap,
            @RequestParam(name="page", defaultValue="0") int page,
            @RequestParam(name="size", defaultValue="2") int size) {
        Page<Meuble> meubs = meubleService.getAllMeublesParPage(page, size);
        modelMap.addAttribute("meubles", meubs);
        modelMap.addAttribute("pages", new int[meubs.getTotalPages()]);
        modelMap.addAttribute("currentPage", page);
        modelMap.addAttribute("size", size);
        return "listemeubles";
    }

    @RequestMapping("/showCreate")
    public String showCreate(ModelMap modelMap) {
        List<Categorie> cats = meubleService.getAllCategories();
        modelMap.addAttribute("meuble", new Meuble());
        modelMap.addAttribute("mode", "new");
        modelMap.addAttribute("categories", cats);
        return "formmeuble";
    }

    @RequestMapping("/savemeuble")
    public String savemeuble(@Valid @ModelAttribute("meuble") Meuble meuble,
            BindingResult bindingResult,
            @RequestParam(name="page", defaultValue="0") int page,
            @RequestParam(name="size", defaultValue="2") int size,
            ModelMap modelMap,
            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            modelMap.addAttribute("categories", meubleService.getAllCategories());
            modelMap.addAttribute("mode", meuble.getIdmeuble() == null ? "new" : "edit");
            return "formmeuble";
        }
        boolean isNew = (meuble.getIdmeuble() == null);
        meubleService.saveMeuble(meuble);
        int currentPage;
        if (isNew) {
            Page<Meuble> meubs = meubleService.getAllMeublesParPage(page, size);
            currentPage = meubs.getTotalPages() - 1;
            redirectAttributes.addFlashAttribute("successMsg", "Meuble ajouté avec succès");
        } else {
            currentPage = page;
            redirectAttributes.addFlashAttribute("successMsg", "Meuble modifié avec succès");
        }
        return "redirect:/listeMeubles?page=" + currentPage + "&size=" + size;
    }

    @RequestMapping("/supprimermeuble")
    public String supprimermeuble(@RequestParam("id") Long id,
            @RequestParam(name="page", defaultValue="0") int page,
            @RequestParam(name="size", defaultValue="2") int size,
            RedirectAttributes redirectAttributes) {
        meubleService.deleteMeubleById(id);
        redirectAttributes.addFlashAttribute("successMsg", "Meuble supprimé avec succès");
        return "redirect:/listeMeubles?page=" + page + "&size=" + size;
    }

    @RequestMapping("/modifiermeuble")
    public String editermeuble(@RequestParam("id") Long id,
            @RequestParam(name="page", defaultValue="0") int page,
            @RequestParam(name="size", defaultValue="2") int size,
            ModelMap modelMap) {
        Meuble m = meubleService.getMeuble(id);
        List<Categorie> cats = meubleService.getAllCategories();
        modelMap.addAttribute("meuble", m);
        modelMap.addAttribute("mode", "edit");
        modelMap.addAttribute("categories", cats);
        modelMap.addAttribute("page", page);
        modelMap.addAttribute("size", size);
        return "formmeuble";
    }
}