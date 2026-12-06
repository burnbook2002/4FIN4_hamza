package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Reservation;

import java.util.List;

public interface IReservationService {
    Reservation ajouterReservation(Reservation reservation);
    void supprimerReservation(Long idReservation);
    Reservation modifierReservation(Reservation reservation);
    List<Reservation> afficherListe();
    Reservation reservationParId(Long idReservation);
    List<Reservation> ajouterListe(List<Reservation> reservations);

}
