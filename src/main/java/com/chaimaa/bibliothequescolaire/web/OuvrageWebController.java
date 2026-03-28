package com.chaimaa.bibliothequescolaire.web;

import com.chaimaa.bibliothequescolaire.entity.Ouvrage;
import com.chaimaa.bibliothequescolaire.service.OuvrageService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/ouvrages")
public class OuvrageWebController {

    private final OuvrageService ouvrageService;

    public OuvrageWebController(OuvrageService ouvrageService) {
        this.ouvrageService = ouvrageService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String niveau,
                       @RequestParam(required = false) Boolean disponible,
                       Model model) {
        model.addAttribute("ouvrages", ouvrageService.getAll(niveau, disponible));
        model.addAttribute("niveau", niveau);
        model.addAttribute("disponible", disponible);
        return "ouvrages/list";
    }

    @GetMapping("/nouveau")
    public String createForm(Model model) {
        Ouvrage ouvrage = new Ouvrage();
        ouvrage.setDisponible(true);
        model.addAttribute("ouvrage", ouvrage);
        model.addAttribute("mode", "create");
        return "ouvrages/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("ouvrage") Ouvrage ouvrage,
                         BindingResult result,
                         RedirectAttributes redirectAttributes,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("mode", "create");
            return "ouvrages/form";
        }
        try {
            ouvrageService.create(ouvrage);
        } catch (IllegalArgumentException e) {
            result.rejectValue("codeBarres", "duplicate", e.getMessage());
            model.addAttribute("mode", "create");
            return "ouvrages/form";
        }
        redirectAttributes.addFlashAttribute("success", "Ouvrage ajouté avec succès.");
        return "redirect:/ouvrages";
    }

    @GetMapping("/{id}/modifier")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("ouvrage", ouvrageService.getById(id));
        model.addAttribute("mode", "edit");
        return "ouvrages/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("ouvrage") Ouvrage ouvrage,
                         BindingResult result,
                         RedirectAttributes redirectAttributes,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("mode", "edit");
            return "ouvrages/form";
        }
        try {
            ouvrageService.update(id, ouvrage);
        } catch (IllegalArgumentException e) {
            result.rejectValue("codeBarres", "duplicate", e.getMessage());
            model.addAttribute("mode", "edit");
            return "ouvrages/form";
        }
        redirectAttributes.addFlashAttribute("success", "Ouvrage modifié avec succès.");
        return "redirect:/ouvrages";
    }

    @PostMapping("/{id}/supprimer")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            ouvrageService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Ouvrage supprimé avec succès.");
        } catch (IllegalStateException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/ouvrages";
    }
}
