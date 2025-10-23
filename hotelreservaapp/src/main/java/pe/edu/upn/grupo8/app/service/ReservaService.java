package pe.edu.upn.grupo8.app.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upn.grupo8.app.model.Habitacion;
import pe.edu.upn.grupo8.app.model.Reserva;
import pe.edu.upn.grupo8.app.repository.HabitacionRepository;
import pe.edu.upn.grupo8.app.repository.ReservaRepository;

import java.time.temporal.ChronoUnit;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final HabitacionRepository habitacionRepository;

    public ReservaService(ReservaRepository reservaRepository, HabitacionRepository habitacionRepository) {
        this.reservaRepository = reservaRepository;
        this.habitacionRepository = habitacionRepository;
    }

    @Transactional
    public Reserva crearReserva(Reserva reserva) {
        Habitacion h = habitacionRepository.findById(reserva.getHabitacion().getId())
            .orElseThrow(() -> new IllegalArgumentException("Habitacion no existe"));

        // RN-001: solo si estado 1 o 5
        if (!(h.getEstado() == 1 || h.getEstado() == 5)) {
            throw new IllegalStateException("Habitación no disponible (RN-001)");
        }

        // RN-002: solo una reserva activa por habitacion
        boolean existeActiva = reservaRepository.existsByHabitacionIdAndActivoTrue(h.getId());
        if (existeActiva) {
            throw new IllegalStateException("Ya existe reserva activa (RN-002)");
        }

        // RN-003: calcular costo
        long dias = ChronoUnit.DAYS.between(reserva.getFechaInicio(), reserva.getFechaFin());
        if (dias <= 0) dias = 1;
        double costo = h.getPrecio() * dias;
        reserva.setCostoReserva(costo);

        // RN-004: guardar reserva y actualizar estado habitacion en la misma transaccion
        Reserva saved = reservaRepository.save(reserva);
        h.setEstado(4); // Reservada
        habitacionRepository.save(h);

        return saved;
    }
}
