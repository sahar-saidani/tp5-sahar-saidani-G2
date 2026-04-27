package tn.fst.tp5saharsaidanig2.service;

import java.util.List;
import tn.fst.tp5saharsaidanig2.entity.ProjetDetail;

public interface ProjetDetailService {

    ProjetDetail ajouterProjetDetail(ProjetDetail projetDetail);

    List<ProjetDetail> recupererTousLesProjetDetails();

    ProjetDetail recupererProjetDetailParId(Long projetDetailId);
}
