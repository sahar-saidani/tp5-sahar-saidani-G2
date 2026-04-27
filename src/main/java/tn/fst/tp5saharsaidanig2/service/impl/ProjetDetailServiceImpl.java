package tn.fst.tp5saharsaidanig2.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.fst.tp5saharsaidanig2.entity.ProjetDetail;
import tn.fst.tp5saharsaidanig2.exception.ResourceNotFoundException;
import tn.fst.tp5saharsaidanig2.repository.ProjetDetailRepository;
import tn.fst.tp5saharsaidanig2.service.ProjetDetailService;

@Service
@Transactional
public class ProjetDetailServiceImpl implements ProjetDetailService {

    private final ProjetDetailRepository projetDetailRepository;

    public ProjetDetailServiceImpl(ProjetDetailRepository projetDetailRepository) {
        this.projetDetailRepository = projetDetailRepository;
    }

    @Override
    public ProjetDetail ajouterProjetDetail(ProjetDetail projetDetail) {
        return projetDetailRepository.save(projetDetail);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjetDetail> recupererTousLesProjetDetails() {
        return projetDetailRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public ProjetDetail recupererProjetDetailParId(Long projetDetailId) {
        return projetDetailRepository.findById(projetDetailId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "ProjetDetail introuvable avec l'id " + projetDetailId));
    }
}
