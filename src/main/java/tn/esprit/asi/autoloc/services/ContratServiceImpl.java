package tn.esprit.asi.autoloc.services;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Contrat;
import tn.esprit.asi.autoloc.repositories.ContratRepository;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService {

    private final ContratRepository rrep;


    @Override
    public Contrat ajouterContrat(Contrat Contrat) {
        return rrep.save(Contrat);
    }

    @Override
    public void supprimerContrat(Long idContrat) {
        rrep.deleteById(idContrat);

    }

    @Override
    public Contrat modifierContrat(Contrat Contrat) {
        return rrep.save(Contrat);
    }

    @Override
    public List<Contrat> afficherListe() {
        return rrep.findAll();
    }

    @Override
    public Contrat ContratParId(Long idContrat) {
        return rrep.findById(idContrat).orElse(null);
    }

    @Override
    public List<Contrat> ajouterListe(List<Contrat> Contrats) {
        return rrep.saveAll(Contrats);
    }
}
