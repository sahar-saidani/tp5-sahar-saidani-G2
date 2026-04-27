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
import tn.fst.tp5saharsaidanig2.entity.ProjetDetail;
import tn.fst.tp5saharsaidanig2.service.ProjetDetailService;

@RestController
@RequestMapping("/projet-detail")
public class ProjetDetailController {

    private final ProjetDetailService projetDetailService;

    public ProjetDetailController(ProjetDetailService projetDetailService) {
        this.projetDetailService = projetDetailService;
    }

    @PostMapping
    public ResponseEntity<ProjetDetail> ajouterProjetDetail(@RequestBody ProjetDetail projetDetail) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(projetDetailService.ajouterProjetDetail(projetDetail));
    }

    @GetMapping
    public List<ProjetDetail> recupererTousLesProjetDetails() {
        return projetDetailService.recupererTousLesProjetDetails();
    }

    @GetMapping("/{projetDetailId}")
    public ProjetDetail recupererProjetDetailParId(@PathVariable Long projetDetailId) {
        return projetDetailService.recupererProjetDetailParId(projetDetailId);
    }
}
