package tn.esprit.asi.autoloc.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.asi.autoloc.entities.Reservation;
import tn.esprit.asi.autoloc.services.IReservationService;

@RestController
@RequestMapping("/reservation")
@RequiredArgsConstructor
public class ReservationController {
    private final IReservationService ires ;

    @PostMapping("/addRes")
    Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return ires.ajouterReservation(reservation);

    }
    @DeleteMapping("/deleteRes/{idReservation}")
    void supprimerReservation(@PathVariable Long idReservation){
        ires.supprimerReservation(idReservation);
        
    }
}
