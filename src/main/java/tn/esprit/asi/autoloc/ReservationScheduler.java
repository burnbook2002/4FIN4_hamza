
package tn.esprit.asi.autoloc;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import tn.esprit.asi.autoloc.entities.Reservation;
import tn.esprit.asi.autoloc.repositories.ReservationRepository;

import java.util.List;

@Component
public class ReservationScheduler {

    @Autowired
    private ReservationRepository reservationRepository;

    @Scheduled(fixedRate = 10000)
    public void afficherModelesReserves() {

        System.out.println("=== SCHEDULER EXECUTE ===");

        List<Reservation> modeles =
                reservationRepository.findAll();

        System.out.println("Liste des modèles réservés :");

        if (modeles.isEmpty()) {
            System.out.println("Aucun véhicule réservé.");
        } else {
            modeles.forEach(System.out::println);
        }

        System.out.println("==============================");
    }
}
