package com.chaimaa.bibliothequescolaire.web;

import com.chaimaa.bibliothequescolaire.entity.Eleve;
import com.chaimaa.bibliothequescolaire.service.EleveService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/eleves")
public class EleveWebController {

    private final EleveService eleveService;

    public EleveWebController(EleveService eleveService) {
        this.eleveService = eleveService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("eleves", eleveService.getAll());
        return "eleves/list";
    }

    @GetMapping("/nouveau")
    public String createForm(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("mode", "create");
        return "eleves/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("eleve") Eleve eleve,
                         BindingResult result,
                         RedirectAttributes redirectAttributes,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("mode", "create");
            return "eleves/form";
        }
        eleveService.create(eleve);
        redirectAttributes.addFlashAttribute("success", "Élève ajouté avec succès.");
        return "redirect:/eleves";
    }

    @GetMapping("/{id}/modifier")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("eleve", eleveService.getById(id));
        model.addAttribute("mode", "edit");
        return "eleves/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("eleve") Eleve eleve,
                         BindingResult result,
                         RedirectAttributes redirectAttributes,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("mode", "edit");
            return "eleves/form";
        }
        eleveService.update(id, eleve);
        redirectAttributes.addFlashAttribute("success", "Élève modifié avec succès.");
        return "redirect:/eleves";
    }

    @PostMapping("/{id}/supprimer")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            eleveService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Élève supprimé avec succès.");
        } catch (IllegalStateException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/eleves";
    }
}
