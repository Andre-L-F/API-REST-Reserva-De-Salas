package andreluiz.ReservaDeSalas.controller;


import andreluiz.ReservaDeSalas.model.Reserva;
import andreluiz.ReservaDeSalas.model.Sala;
import andreluiz.ReservaDeSalas.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    // SALAS
    @PostMapping("/salas")
    public ResponseEntity<Sala> criarSala(@Valid @RequestBody Sala sala) {
        return ResponseEntity.ok(reservaService.criarSala(sala));
    }

    @GetMapping("/salas")
    public ResponseEntity<List<Sala>> listarSalas() {
        return ResponseEntity.ok(reservaService.listarSalas());
    }

    // RESERVAS
    @PostMapping("/reservas")
    public ResponseEntity<Reserva> criarReserva(@Valid @RequestBody Reserva reserva) {
        return ResponseEntity.ok(reservaService.criarReserva(reserva));
    }

    @GetMapping("/reservas")
    public ResponseEntity<List<Reserva>> listarReservas() {
        return ResponseEntity.ok(reservaService.listarReservas());
    }
}