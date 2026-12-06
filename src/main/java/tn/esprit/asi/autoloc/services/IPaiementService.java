package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Paiement;

import java.util.List;

public interface IPaiementService {
    Paiement ajouterPaiement(Paiement Paiement);
    void supprimerPaiement(Long idPaiement);
    Paiement modifierPaiement(Paiement Paiement);
    List<Paiement> afficherListe();
    Paiement PaiementParId(Long idPaiement);
    List<Paiement> ajouterListe(List<Paiement> Paiements);

}
