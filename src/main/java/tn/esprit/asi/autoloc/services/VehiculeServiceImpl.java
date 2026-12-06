
package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.asi.autoloc.entities.Vehicule;
import tn.esprit.asi.autoloc.entities.Equipement;

import tn.esprit.asi.autoloc.repositories.VehiculeRepository;
import tn.esprit.asi.autoloc.repositories.EquipementRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final VehiculeRepository rrep;
    private final EquipementRepository erep;

    @Override
    public Vehicule ajouterVehicule(Vehicule Vehicule) {
        return rrep.save(Vehicule);
    }

    @Override
    public void supprimerVehicule(Long idVehicule) {
        rrep.deleteById(idVehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule Vehicule) {
        return rrep.save(Vehicule);
    }

    @Override
    public List<Vehicule> afficherListe() {
        return rrep.findAll();
    }

    @Override
    public Vehicule VehiculeParId(Long idVehicule) {
        return rrep.findById(idVehicule).orElse(null);
    }

    @Override
    public List<Vehicule> ajouterListe(List<Vehicule> Vehicules) {
        return rrep.saveAll(Vehicules);
    }

    // Nouvelle méthode : affecter un équipement à un véhicule
    @Transactional
    @Override
    public void affecter(String im, Equipement equipement) {

        Vehicule v = rrep.findByImmatriculation(im)
                .orElseThrow(() ->
                        new RuntimeException("Véhicule introuvable"));

        erep.save(equipement);

        v.getEquipements().add(equipement);

        rrep.save(v);
    }
}
