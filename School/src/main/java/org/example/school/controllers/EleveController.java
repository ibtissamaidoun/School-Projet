package org.example.school.controllers;


import lombok.Data;
import jakarta.validation.constraints.NotBlank;

import lombok.RequiredArgsConstructor;
import org.example.school.entities.Eleve;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.example.school.services.EleveService;
import org.example.school.repositories.FiliereRepository;
import org.example.school.repositories.CoursRepository;



import java.util.List;

@Controller
@RequestMapping("/eleves")

public class EleveController {

    private final EleveService eleveService;
    private final FiliereRepository filiereRepository;
    private final CoursRepository coursRepository;

    public EleveController(EleveService eleveService, FiliereRepository filiereRepository, CoursRepository coursRepository) {
        this.eleveService = eleveService;
        this.filiereRepository = filiereRepository;
        this.coursRepository = coursRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("eleves", eleveService.listEleves());
        return "eleves/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("form", new EleveForm());
        model.addAttribute("filieres", filiereRepository.findAll());
        model.addAttribute("allCours", coursRepository.findAll());
        return "eleves/form";
    }

    @PostMapping
    public String create(@ModelAttribute("form") EleveForm form) {
        Eleve eleve =  new Eleve();
        eleve.setNom(form.getNom());
        eleve.setPrenom(form.getPrenom());

        eleveService.createEleve(eleve, form.getFiliereId(), form.getCoursIds());
        return "redirect:/eleves";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable("id") Long id, Model model) {
        model.addAttribute("eleve", eleveService.getEleve(id));
        return "eleves/details";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable("id") Long id, Model model) {
        Eleve eleve = eleveService.getEleve(id);

        EleveForm form = new EleveForm();
        form.setNom(eleve.getNom());
        form.setPrenom(eleve.getPrenom());
        if (eleve.getFiliere() != null) {
            // adapte si ton id filiere s'appelle filiere_id
            form.setFiliereId(eleve.getFiliere().getId());
        }
        form.setCoursIds(eleve.getCours().stream().map(C -> C.getCours_id()).toList());

        model.addAttribute("eleveId", id);
        model.addAttribute("form", form);
        model.addAttribute("filieres", filiereRepository.findAll());
        model.addAttribute("allCours", coursRepository.findAll());
        return "eleves/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable("id") Long id, @ModelAttribute("form") EleveForm form) {
        Eleve eleveData =  new Eleve();
        eleveData.setNom(form.getNom());
        eleveData.setPrenom(form.getPrenom());

        eleveService.updateEleve(id, eleveData, form.getFiliereId(), form.getCoursIds());
        return "redirect:/eleves";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id) {
        eleveService.deleteEleve(id);
        return "redirect:/eleves";
    }


    public static class EleveForm {

        @NotBlank
        private String nom;

        @NotBlank
        private String prenom;

        private Long filiereId;

        private java.util.List<Long> coursIds = new java.util.ArrayList<>();

        public String getNom() { return nom; }
        public void setNom(String nom) { this.nom = nom; }

        public String getPrenom() { return prenom; }
        public void setPrenom(String prenom) { this.prenom = prenom; }

        public Long getFiliereId() { return filiereId; }
        public void setFiliereId(Long filiereId) { this.filiereId = filiereId; }

        public java.util.List<Long> getCoursIds() { return coursIds; }
        public void setCoursIds(java.util.List<Long> coursIds) { this.coursIds = coursIds; }
    }

}
