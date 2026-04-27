package tn.fst.tp5saharsaidanig2.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.fst.tp5saharsaidanig2.entity.Equipe;
import tn.fst.tp5saharsaidanig2.entity.Projet;
import tn.fst.tp5saharsaidanig2.entity.ProjetDetail;
import tn.fst.tp5saharsaidanig2.exception.ResourceNotFoundException;
import tn.fst.tp5saharsaidanig2.repository.EquipeRepository;
import tn.fst.tp5saharsaidanig2.repository.ProjetDetailRepository;
import tn.fst.tp5saharsaidanig2.repository.ProjetRepository;
import tn.fst.tp5saharsaidanig2.service.ProjetService;

@Service
@Transactional
public class ProjetServiceImpl implements ProjetService {

    private final ProjetRepository projetRepository;
    private final ProjetDetailRepository projetDetailRepository;
    private final EquipeRepository equipeRepository;

    public ProjetServiceImpl(
            ProjetRepository projetRepository,
            ProjetDetailRepository projetDetailRepository,
            EquipeRepository equipeRepository) {
        this.projetRepository = projetRepository;
        this.projetDetailRepository = projetDetailRepository;
        this.equipeRepository = equipeRepository;
    }

    @Override
    public Projet ajouterProjet(Projet projet) {
        if (projet.getProjetDetail() != null) {
            lierProjetEtDetail(projet, projet.getProjetDetail());
        }
        return projetRepository.save(projet);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Projet> recupererTousLesProjets() {
        return projetRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Projet recupererProjetParId(Long projetId) {
        return getProjetOrThrow(projetId);
    }

    @Override
    public Projet ajouterProjetEtProjetDetail(Projet projet) {
        if (projet.getProjetDetail() == null) {
            throw new IllegalArgumentException("Le projet doit contenir un projetDetail.");
        }
        lierProjetEtDetail(projet, projet.getProjetDetail());
        return projetRepository.save(projet);
    }

    @Override
    public Projet affecterProjetDetailAProjet(Long projetId, Long projetDetailId) {
        Projet projet = getProjetOrThrow(projetId);
        ProjetDetail projetDetail = getProjetDetailOrThrow(projetDetailId);
        lierProjetEtDetail(projet, projetDetail);
        projetDetailRepository.save(projetDetail);
        return projetRepository.save(projet);
    }

    @Override
    public Projet affecterProjetAEquipe(Long projetId, Long equipeId) {
        Projet projet = getProjetOrThrow(projetId);
        Equipe equipe = getEquipeOrThrow(equipeId);
        lierProjetEtEquipe(projet, equipe);
        return projetRepository.save(projet);
    }

    @Override
    public Projet ajouterProjetEtAffecterProjetDetail(Projet projet, Long projetDetailId) {
        ProjetDetail projetDetail = getProjetDetailOrThrow(projetDetailId);
        lierProjetEtDetail(projet, projetDetail);
        return projetRepository.save(projet);
    }

    @Override
    public Projet desaffecterProjetDetail(Long projetId) {
        Projet projet = getProjetOrThrow(projetId);
        ProjetDetail projetDetail = projet.getProjetDetail();

        if (projetDetail != null) {
            projet.setProjetDetail(null);
            projetDetail.setProjet(null);
            projetDetailRepository.save(projetDetail);
        }

        return projetRepository.save(projet);
    }

    @Override
    public Projet desaffecterProjetDeEquipe(Long projetId, Long equipeId) {
        Projet projet = getProjetOrThrow(projetId);
        Equipe equipe = getEquipeOrThrow(equipeId);
        delierProjetEtEquipe(projet, equipe);
        return projetRepository.save(projet);
    }

    private Projet getProjetOrThrow(Long projetId) {
        return projetRepository.findById(projetId)
                .orElseThrow(() -> new ResourceNotFoundException("Projet introuvable avec l'id " + projetId));
    }

    private ProjetDetail getProjetDetailOrThrow(Long projetDetailId) {
        return projetDetailRepository.findById(projetDetailId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "ProjetDetail introuvable avec l'id " + projetDetailId));
    }

    private Equipe getEquipeOrThrow(Long equipeId) {
        return equipeRepository.findById(equipeId)
                .orElseThrow(() -> new ResourceNotFoundException("Equipe introuvable avec l'id " + equipeId));
    }

    private void lierProjetEtDetail(Projet projet, ProjetDetail projetDetail) {
        ProjetDetail ancienDetail = projet.getProjetDetail();
        if (ancienDetail != null && ancienDetail != projetDetail) {
            ancienDetail.setProjet(null);
        }

        Projet ancienProjet = projetDetail.getProjet();
        if (ancienProjet != null && ancienProjet != projet) {
            ancienProjet.setProjetDetail(null);
        }

        projet.setProjetDetail(projetDetail);
        projetDetail.setProjet(projet);
    }

    private void lierProjetEtEquipe(Projet projet, Equipe equipe) {
        projet.getEquipes().add(equipe);
        equipe.getProjets().add(projet);
    }

    private void delierProjetEtEquipe(Projet projet, Equipe equipe) {
        projet.getEquipes().remove(equipe);
        equipe.getProjets().remove(projet);
    }
}
