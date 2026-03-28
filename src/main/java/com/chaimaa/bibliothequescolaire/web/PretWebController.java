package com.chaimaa.bibliothequescolaire.web;

import com.chaimaa.bibliothequescolaire.dto.PretRequest;
import com.chaimaa.bibliothequescolaire.web.form.PretForm;
import com.chaimaa.bibliothequescolaire.dto.RetourRequest;
import com.chaimaa.bibliothequescolaire.service.EleveService;
import com.chaimaa.bibliothequescolaire.service.OuvrageService;
import com.chaimaa.bibliothequescolaire.service.PretService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/prets")
public class PretWebController {

    private final PretService pretService;
    private final OuvrageService ouvrageService;
    private final EleveService eleveService;

    public PretWebController(PretService pretService, OuvrageService ouvrageService, EleveService eleveService) {
        this.pretService = pretService;
        this.ouvrageService = ouvrageService;
        this.eleveService = eleveService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String classe, Model model) {
        model.addAttribute("prets", pretService.getAll());
        model.addAttribute("retards", (classe != null && !classe.isBlank()) ? pretService.getRetardsParClasse(classe) : null);
        model.addAttribute("classe", classe);
        return "prets/list";
    }

    @GetMapping("/nouveau")
    public String createForm(Model model) {
        PretForm form = new PretForm();
        form.setDatePret(LocalDate.now());
        form.setDateRetourPrevu(LocalDate.now().plusDays(7));
        model.addAttribute("pretForm", form);
        model.addAttribute("ouvrages", ouvrageService.getAll(null, true));
        model.addAttribute("eleves", eleveService.getAll());
        return "prets/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("pretForm") PretForm form,
                         BindingResult result,
                         RedirectAttributes redirectAttributes,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("ouvrages", ouvrageService.getAll(null, true));
            model.addAttribute("eleves", eleveService.getAll());
            return "prets/form";
        }
        PretRequest request = new PretRequest(form.getDatePret(), form.getDateRetourPrevu(), form.getOuvrageId(), form.getEleveId());
        pretService.create(request);
        redirectAttributes.addFlashAttribute("success", "Prêt enregistré avec succès.");
        return "redirect:/prets";
    }

    @PostMapping("/{id}/retour")
    public String retour(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        pretService.enregistrerRetour(id, new RetourRequest(LocalDate.now()));
        redirectAttributes.addFlashAttribute("success", "Retour enregistré avec succès.");
        return "redirect:/prets";
    }

    @PostMapping("/{id}/supprimer")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        pretService.delete(id);
        redirectAttributes.addFlashAttribute("success", "Prêt supprimé avec succès.");
        return "redirect:/prets";
    }

    @GetMapping("/statistiques")
    public String stats(Model model) {
        var statsNiveau = pretService.getStatsPretsParNiveau();
        var statsRetards = pretService.getStatsRetardsParMois();

        long maxPrets = statsNiveau.stream()
                .mapToLong(s -> s.nombrePrets() == null ? 0L : s.nombrePrets())
                .max()
                .orElse(0L);

        long maxRetards = statsRetards.stream()
                .mapToLong(s -> s.nombreRetards() == null ? 0L : s.nombreRetards())
                .max()
                .orElse(0L);

        List<ChartItem> niveauChart = statsNiveau.stream()
                .map(s -> new ChartItem(
                        s.niveau() == null ? "Non défini" : s.niveau(),
                        s.nombrePrets() == null ? 0L : s.nombrePrets(),
                        computePercent(s.nombrePrets() == null ? 0L : s.nombrePrets(), maxPrets)
                ))
                .toList();

        List<ChartItem> retardChart = statsRetards.stream()
                .map(s -> new ChartItem(
                        String.format("%02d/%d", s.mois(), s.annee()),
                        s.nombreRetards() == null ? 0L : s.nombreRetards(),
                        computePercent(s.nombreRetards() == null ? 0L : s.nombreRetards(), maxRetards)
                ))
                .toList();

        model.addAttribute("statsNiveau", statsNiveau);
        model.addAttribute("statsRetards", statsRetards);
        model.addAttribute("niveauChart", niveauChart);
        model.addAttribute("retardChart", retardChart);
        return "prets/stats";
    }

    private int computePercent(long value, long max) {
        if (max <= 0) {
            return 0;
        }
        return (int) Math.max(8, Math.round((value * 100.0) / max));
    }

    public record ChartItem(String label, Long value, int percent) {
    }
}
