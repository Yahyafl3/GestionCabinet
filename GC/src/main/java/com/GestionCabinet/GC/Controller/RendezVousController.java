package com.GestionCabinet.GC.Controller;

import com.GestionCabinet.GC.Service.Traitement.RendezVousService;
import com.GestionCabinet.GC.dto.RendezVousDTO;
import com.GestionCabinet.GC.entities.RendezVous;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rendezvous")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class RendezVousController {
    private final RendezVousService rendezVousService;

    @GetMapping
    public ResponseEntity<List<RendezVousDTO>> getAll() {
        return ResponseEntity.ok(rendezVousService.getAllRendezVous());
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<RendezVousDTO>> getByPatient(
            @PathVariable Long patientId) {
        return ResponseEntity.ok(rendezVousService.getRendezVousByPatient(patientId));
    }

    @PostMapping
    public ResponseEntity<RendezVous> create(@RequestBody RendezVousDTO dto) {
        return ResponseEntity.ok(rendezVousService.createRendezVous(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RendezVousDTO> update(@PathVariable Long id,
                                                @RequestBody RendezVousDTO dto) {
        return ResponseEntity.ok(rendezVousService.updateRendezVous(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        rendezVousService.deleteRendezVous(id);
        return ResponseEntity.noContent().build();
    }
}