package pe.edu.upn.grupo8.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upn.grupo8.app.model.Habitacion;

import java.util.Optional;

public interface HabitacionRepository extends JpaRepository<Habitacion, Long> {
    Optional<Habitacion> findByNumero(String numero);
}
