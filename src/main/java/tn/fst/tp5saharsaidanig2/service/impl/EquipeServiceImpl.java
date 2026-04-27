package tn.fst.tp5saharsaidanig2.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.fst.tp5saharsaidanig2.entity.Equipe;
import tn.fst.tp5saharsaidanig2.exception.ResourceNotFoundException;
import tn.fst.tp5saharsaidanig2.repository.EquipeRepository;
import tn.fst.tp5saharsaidanig2.service.EquipeService;

@Service
@Transactional
public class EquipeServiceImpl implements EquipeService {

    private final EquipeRepository equipeRepository;

    public EquipeServiceImpl(EquipeRepository equipeRepository) {
        this.equipeRepository = equipeRepository;
    }

    @Override
    public Equipe ajouterEquipe(Equipe equipe) {
        return equipeRepository.save(equipe);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Equipe> recupererToutesLesEquipes() {
        return equipeRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Equipe recupererEquipeParId(Long equipeId) {
        return equipeRepository.findById(equipeId)
                .orElseThrow(() -> new ResourceNotFoundException("Equipe introuvable avec l'id " + equipeId));
    }
}
