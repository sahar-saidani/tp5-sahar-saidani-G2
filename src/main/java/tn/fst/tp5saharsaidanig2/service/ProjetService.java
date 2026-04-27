package tn.fst.tp5saharsaidanig2.service;

import java.util.List;
import tn.fst.tp5saharsaidanig2.entity.Projet;

public interface ProjetService {

    Projet ajouterProjet(Projet projet);

    List<Projet> recupererTousLesProjets();

    Projet recupererProjetParId(Long projetId);

    Projet ajouterProjetEtProjetDetail(Projet projet);

    Projet affecterProjetDetailAProjet(Long projetId, Long projetDetailId);

    Projet affecterProjetAEquipe(Long projetId, Long equipeId);

    Projet ajouterProjetEtAffecterProjetDetail(Projet projet, Long projetDetailId);

    Projet desaffecterProjetDetail(Long projetId);

    Projet desaffecterProjetDeEquipe(Long projetId, Long equipeId);
}
