package pe.edu.upn.grupo8.app.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "reserva")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // referencia a habitacion (simplificado)
    @ManyToOne(optional = false)
    @JoinColumn(name = "habitacion_id")
    private Habitacion habitacion;

    private Long clienteId;
    private Long empleadoId;

    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    private Double costoReserva;

    private Boolean activo = true;
}
