package pe.edu.upn.grupo8.app.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upn.grupo8.app.model.Habitacion;
import pe.edu.upn.grupo8.app.repository.HabitacionRepository;

import java.util.List;

@RestController
@RequestMapping("/api/habitaciones")
public class HabitacionController {

    private final HabitacionRepository habitacionRepository;

    public HabitacionController(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }

    @GetMapping
    public List<Habitacion> listar() {
        return habitacionRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Habitacion h) {
        Habitacion saved = habitacionRepository.save(h);
        return ResponseEntity.ok(saved);
    }
    @GetMapping("/{id}")
public ResponseEntity<Habitacion> obtener(@PathVariable Long id) {
    return habitacionRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}

    @PutMapping("/{id}")
    public ResponseEntity<Habitacion> actualizar(@PathVariable Long id, @RequestBody Habitacion h) {
        return habitacionRepository.findById(id)
                .map(existing -> {
                    existing.setNumero(h.getNumero());
                    existing.setTipo(h.getTipo());
                    existing.setPrecio(h.getPrecio());
                    existing.setEstado(h.getEstado());
                    habitacionRepository.save(existing);
                    return ResponseEntity.ok(existing);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        habitacionRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    
}

