package cz.jirka.osobaAplikace.controller;

import cz.jirka.osobaAplikace.model.Osoba;
import cz.jirka.osobaAplikace.repository.OsobaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class OsobaController {

    private final OsobaRepository osobaRepository;

    public OsobaController(OsobaRepository osobaRepository) {
        this.osobaRepository = osobaRepository;
    }

    @GetMapping("/")
    public String seznam(Model model) {
        model.addAttribute("osoby", osobaRepository.findAll());
        return "seznam";
    }

    @GetMapping("/nova")
    public String novaOsobaForm(Model model) {
        model.addAttribute("osoba", new Osoba());
        return "nova";
    }

    @PostMapping("/ulozit")
    public String ulozitOsobu(@ModelAttribute Osoba osoba) {
        osobaRepository.save(osoba);
        return "redirect:/";
    }
}
