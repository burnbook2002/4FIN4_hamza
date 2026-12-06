package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Employe;
import tn.esprit.asi.autoloc.entities.Equipement;
import tn.esprit.asi.autoloc.repositories.EmployeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private final EmployeRepository rrep;

    @Override
    public Employe ajouterEquipement(Equipement Equipement) {
        return null;
    }

    @Override
    public void supprimerEquipement(Long idEquipement) {

    }

    @Override
    public Equipement modifierEquipement(Equipement Equipement) {
        return null;
    }

    @Override
    public List<Equipement> afficherListe() {
        return List.of();
    }

    @Override
    public Equipement EquipementParId(Long idEquipement) {
        return null;
    }

    @Override
    public List<Equipement> ajouterListe(List<Equipement> Equipements) {
        return List.of();
    }



}