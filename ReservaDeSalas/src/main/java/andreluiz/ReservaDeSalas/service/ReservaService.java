package andreluiz.ReservaDeSalas.service;

import andreluiz.ReservaDeSalas.model.Reserva;
import andreluiz.ReservaDeSalas.model.Sala;
import andreluiz.ReservaDeSalas.repository.ReservaRepository;
import andreluiz.ReservaDeSalas.repository.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final SalaRepository salaRepository;

    public ReservaService(ReservaRepository reservaRepository, SalaRepository salaRepository) {
        this.reservaRepository = reservaRepository;
        this.salaRepository = salaRepository;
    }

    public Reserva criarReserva(Reserva reserva) {
        // Verificar se a sala existe
        Optional<Sala> salaOpt = salaRepository.findById(reserva.getSala().getId());
        if (salaOpt.isEmpty()) {
            throw new RuntimeException("Sala não encontrada");
        }
        Sala sala = salaOpt.get();

        // Verificar conflitos de horário
        List<Reserva> conflitos = reservaRepository.findConflitos(sala, reserva.getInicio(), reserva.getFim());
        if (!conflitos.isEmpty()) {
            throw new RuntimeException("Conflito de horário para esta sala");
        }

        reserva.setSala(sala);
        return reservaRepository.save(reserva);
    }

    public List<Reserva> listarReservas() {
        return reservaRepository.findAll();
    }

    public List<Sala> listarSalas() {
        return salaRepository.findAll();
    }

    public Sala criarSala(Sala sala) {
        return salaRepository.save(sala);
    }
}