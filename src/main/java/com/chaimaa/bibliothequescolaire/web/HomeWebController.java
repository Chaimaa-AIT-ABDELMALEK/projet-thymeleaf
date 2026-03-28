package com.chaimaa.bibliothequescolaire.web;

import com.chaimaa.bibliothequescolaire.service.EleveService;
import com.chaimaa.bibliothequescolaire.service.OuvrageService;
import com.chaimaa.bibliothequescolaire.service.PretService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeWebController {

    private final OuvrageService ouvrageService;
    private final EleveService eleveService;
    private final PretService pretService;

    public HomeWebController(OuvrageService ouvrageService, EleveService eleveService, PretService pretService) {
        this.ouvrageService = ouvrageService;
        this.eleveService = eleveService;
        this.pretService = pretService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("nbOuvrages", ouvrageService.getAll(null, null).size());
        model.addAttribute("nbEleves", eleveService.getAll().size());
        model.addAttribute("nbPrets", pretService.getAll().size());
        model.addAttribute("statsNiveau", pretService.getStatsPretsParNiveau());
        model.addAttribute("statsRetards", pretService.getStatsRetardsParMois());
        return "index";
    }
}
