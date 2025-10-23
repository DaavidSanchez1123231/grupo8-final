package pe.edu.upn.grupo8.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upn.grupo8.app.model.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    boolean existsByHabitacionIdAndActivoTrue(Long habitacionId);
}
