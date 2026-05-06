package com.GestionCabinet.GC.Controller;

import com.GestionCabinet.GC.Service.Traitement.CalendrierService;
import com.GestionCabinet.GC.dto.CalendrierDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/calendrier")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class CalendrierController {
    private final CalendrierService calendrierService;

    @GetMapping("/dentiste/{dentisteId}")
    public ResponseEntity<List<CalendrierDTO>> getByDentiste(
            @PathVariable Long dentisteId) {
        return ResponseEntity.ok(calendrierService.getCreneauxByDentiste(dentisteId));
    }

    @GetMapping("/assistante/{assistanteId}")
    public ResponseEntity<List<CalendrierDTO>> getByAssistante(
            @PathVariable Long assistanteId) {
        return ResponseEntity.ok(calendrierService.getCreneauxByAssistante(assistanteId));
    }

    @PostMapping
    public ResponseEntity<CalendrierDTO> create(@RequestBody CalendrierDTO dto) {
        return ResponseEntity.ok(calendrierService.createCreneau(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        calendrierService.deleteCreneau(id);
        return ResponseEntity.noContent().build();
    }
}