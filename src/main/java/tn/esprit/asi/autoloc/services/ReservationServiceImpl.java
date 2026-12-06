package tn.esprit.asi.autoloc.services;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Reservation;
import tn.esprit.asi.autoloc.repositories.ReservationRepository;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository rrep;


    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        System.out.println("start:"+System.currentTimeMillis());
        Reservation r = rrep.save(reservation) ;
        if (r.getDateDebut() == null)
            throw new RuntimeException("Date de début est obligatoire");
        System.out.println("end:"+System.currentTimeMillis());
        return r ;
    }

    @Override
    public void supprimerReservation(Long idReservation) {
        rrep.deleteById(idReservation);

    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return rrep.save(reservation);
    }

    @Override
    public List<Reservation> afficherListe() {
        return rrep.findAll();
    }

    @Override
    public Reservation reservationParId(Long idReservation) {
        return rrep.findById(idReservation).orElse(null);
    }

    @Override
    public List<Reservation> ajouterListe(List<Reservation> reservations) {
        return rrep.saveAll(reservations);
    }
}
