package org.example.school.controllers;


import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.example.school.entities.Cours;
import org.example.school.repositories.FiliereRepository;
import org.example.school.services.CoursService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cours")

public class CoursController {


    private final FiliereRepository filiereRepository;
    private final CoursService coursService;


    public CoursController(FiliereRepository filiereRepository, CoursService coursService) {
        this.filiereRepository = filiereRepository;
        this.coursService = coursService;}

    @GetMapping
    public String list(Model model) {
        model.addAttribute("coursList", coursService.listCours());
        return "cours/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("form", new CoursForm());
        model.addAttribute("filieres", filiereRepository.findAll());
        return "cours/form";
    }

    @PostMapping
    public String create(@ModelAttribute("form") CoursForm form) {
        Cours c = new Cours();
        c.setCode(form.getCode());
        c.setIntutule(form.getIntitule());


        coursService.createCours(c, form.getFiliereIds());
        return "redirect:/cours";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("cours", coursService.getCours(id));
        model.addAttribute("filieres", filiereRepository.findAll());
        return "cours/details";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Cours c = coursService.getCours(id);

        CoursForm form = new CoursForm();
        form.setCode(c.getCode());
        form.setIntitule(c.getIntutule());

        form.setFiliereIds(
                c.getFilieres().stream()
                        .map(f -> (Long) f.getId())
                        .toList()
        );


        model.addAttribute("coursId", id);
        model.addAttribute("form", form);
        model.addAttribute("filieres", filiereRepository.findAll());
        return "cours/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("form") CoursForm form) {
        Cours cData = new Cours();
        cData.setCode(form.getCode());
        cData.setIntutule(form.getIntitule());

        coursService.updateCours(id, cData, form.getFiliereIds());
        return "redirect:/cours";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        coursService.deleteCours(id);
        return "redirect:/cours";
    }

    @PostMapping("/{id}/filieres/add")
    public String addFiliere(@PathVariable Long id, @RequestParam Long filiereId) {
        coursService.addFiliereToCours(id, filiereId);
        return "redirect:/cours/" + id;
    }

    @PostMapping("/{id}/filieres/{filiereId}/remove")
    public String removeFiliere(@PathVariable Long id, @PathVariable Long filiereId) {
        coursService.removeFiliereFromCours(id, filiereId);
        return "redirect:/cours/" + id;
    }


    public static class CoursForm {
        private String code;
        private String intitule;
        private java.util.List<Long> filiereIds = new java.util.ArrayList<>();

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getIntitule() { return intitule; }
        public void setIntitule(String intitule) { this.intitule = intitule; }

        public java.util.List<Long> getFiliereIds() { return filiereIds; }
        public void setFiliereIds(java.util.List<Long> filiereIds) { this.filiereIds = filiereIds; }
    }

}
