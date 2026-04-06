package andreluiz.ReservaDeSalas.repository;


import andreluiz.ReservaDeSalas.model.Reserva;
import andreluiz.ReservaDeSalas.model.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    @Query("SELECT r FROM Reserva r WHERE r.sala = :sala AND " +
            "(:inicio < r.fim AND :fim > r.inicio)")
    List<Reserva> findConflitos(@Param("sala") Sala sala,
                                @Param("inicio") LocalDateTime inicio,
                                @Param("fim") LocalDateTime fim);
}