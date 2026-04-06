package andreluiz.ReservaDeSalas.repository;


import andreluiz.ReservaDeSalas.model.Sala;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalaRepository extends JpaRepository<Sala, Long> {
}