package org.example.school.controllers;


import lombok.RequiredArgsConstructor;
import org.example.school.entities.Filiere;
import org.example.school.repositories.CoursRepository;
import org.example.school.services.FiliereService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/filieres")

public class FiliereController {

    private final FiliereService filiereService;
    private final CoursRepository coursRepository;

    public FiliereController(FiliereService filiereService, CoursRepository coursRepository) {
        this.filiereService = filiereService;
        this.coursRepository = coursRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("filieres", filiereService.GetFilieres());
        return "filieres/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("filiere", new Filiere());
        return "filieres/form";
    }

    @PostMapping
    public String create(@ModelAttribute Filiere filiere) {
        filiereService.CreateFiliere(filiere);
        return "redirect:/filieres";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        Filiere f = filiereService.GetFiliereById(id);
        model.addAttribute("filiere", f);
        model.addAttribute("allCours", coursRepository.findAll()); // pour ajouter un cours à la filière
        return "filieres/details";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("filiereId", id);
        model.addAttribute("filiere", filiereService.GetFiliereById(id));
        return "filieres/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Filiere filiere) {
        filiereService.updateFiliere(id, filiere);
        return "redirect:/filieres";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        filiereService.deleteFiliere(id);
        return "redirect:/filieres";
    }

    @PostMapping("/{id}/cours/add")
    public String addCours(@PathVariable Long id, @RequestParam Long coursId) {
        filiereService.addCoursToFiliere(id, coursId);
        return "redirect:/filieres/" + id;
    }

    @PostMapping("/{id}/cours/{coursId}/remove")
    public String removeCours(@PathVariable Long id, @PathVariable Long coursId) {
        filiereService.removeCoursFromFiliere(id, coursId);
        return "redirect:/filieres/" + id;
    }
}
