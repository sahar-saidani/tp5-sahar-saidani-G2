package tn.fst.tp5saharsaidanig2.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.fst.tp5saharsaidanig2.entity.Equipe;
import tn.fst.tp5saharsaidanig2.service.EquipeService;

@RestController
@RequestMapping("/equipe")
public class EquipeController {

    private final EquipeService equipeService;

    public EquipeController(EquipeService equipeService) {
        this.equipeService = equipeService;
    }

    @PostMapping
    public ResponseEntity<Equipe> ajouterEquipe(@RequestBody Equipe equipe) {
        return ResponseEntity.status(HttpStatus.CREATED).body(equipeService.ajouterEquipe(equipe));
    }

    @GetMapping
    public List<Equipe> recupererToutesLesEquipes() {
        return equipeService.recupererToutesLesEquipes();
    }

    @GetMapping("/{equipeId}")
    public Equipe recupererEquipeParId(@PathVariable Long equipeId) {
        return equipeService.recupererEquipeParId(equipeId);
    }
}
