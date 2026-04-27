package tn.fst.tp5saharsaidanig2.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.fst.tp5saharsaidanig2.entity.Projet;
import tn.fst.tp5saharsaidanig2.service.ProjetService;

@RestController
@RequestMapping("/projet")
public class ProjetController {

    private final ProjetService projetService;

    public ProjetController(ProjetService projetService) {
        this.projetService = projetService;
    }

    @PostMapping
    public ResponseEntity<Projet> ajouterProjet(@RequestBody Projet projet) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projetService.ajouterProjet(projet));
    }

    @GetMapping
    public List<Projet> recupererTousLesProjets() {
        return projetService.recupererTousLesProjets();
    }

    @GetMapping("/{projetId}")
    public Projet recupererProjetParId(@PathVariable Long projetId) {
        return projetService.recupererProjetParId(projetId);
    }

    @PostMapping("/ajouter-projet-et-projet-detail")
    public ResponseEntity<Projet> ajouterProjetEtProjetDetail(@RequestBody Projet projet) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projetService.ajouterProjetEtProjetDetail(projet));
    }

    @PutMapping("/affecter-projet-detail-a-projet/{projetId}/{projetDetailId}")
    public Projet affecterProjetDetailAProjet(
            @PathVariable Long projetId,
            @PathVariable Long projetDetailId) {
        return projetService.affecterProjetDetailAProjet(projetId, projetDetailId);
    }

    @PutMapping({"/affecter-projet-equipe/{projetId}/{equipeId}", "/affecter-projet-a-equipe/{projetId}/{equipeId}"})
    public Projet affecterProjetAEquipe(
            @PathVariable Long projetId,
            @PathVariable Long equipeId) {
        return projetService.affecterProjetAEquipe(projetId, equipeId);
    }

    @PostMapping("/ajouter-projet-et-affecter-projet-detail/{projetDetailId}")
    public ResponseEntity<Projet> ajouterProjetEtAffecterProjetDetail(
            @RequestBody Projet projet,
            @PathVariable Long projetDetailId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(projetService.ajouterProjetEtAffecterProjetDetail(projet, projetDetailId));
    }

    @PutMapping("/desaffecter-projet-detail/{projetId}")
    public Projet desaffecterProjetDetail(@PathVariable Long projetId) {
        return projetService.desaffecterProjetDetail(projetId);
    }

    @PutMapping({"/desaffecter-projet-de-equipe/{projetId}/{equipeId}", "/desaffecter-projet-equipe/{projetId}/{equipeId}"})
    public Projet desaffecterProjetDeEquipe(
            @PathVariable Long projetId,
            @PathVariable Long equipeId) {
        return projetService.desaffecterProjetDeEquipe(projetId, equipeId);
    }
}
