package com.GestionCabinet.GC.Controller;

import com.GestionCabinet.GC.Service.Traitement.FactureService;
import com.GestionCabinet.GC.dto.FactureDTO;
import com.GestionCabinet.GC.entities.Facture;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/factures")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class FactureController {

    private final FactureService factureService;

    @PostMapping
    public ResponseEntity<Facture> create(@RequestBody FactureDTO dto) {
        return ResponseEntity.ok(factureService.createFacture(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FactureDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(factureService.getFactureById(id));
    }

    @GetMapping
    public ResponseEntity<List<FactureDTO>> getAll() {
        return ResponseEntity.ok(factureService.getAllFactures());
    }

    @PutMapping("/{id}/statut")
    public ResponseEntity<FactureDTO> updateStatut(@PathVariable Long id,
                                                   @RequestParam String statut) {
        return ResponseEntity.ok(factureService.updateStatut(id, statut));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        factureService.deleteFactureById(id);
        return ResponseEntity.noContent().build();
    }
}