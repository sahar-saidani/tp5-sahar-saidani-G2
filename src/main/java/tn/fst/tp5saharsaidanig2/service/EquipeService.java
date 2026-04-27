package tn.fst.tp5saharsaidanig2.service;

import java.util.List;
import tn.fst.tp5saharsaidanig2.entity.Equipe;

public interface EquipeService {

    Equipe ajouterEquipe(Equipe equipe);

    List<Equipe> recupererToutesLesEquipes();

    Equipe recupererEquipeParId(Long equipeId);
}
