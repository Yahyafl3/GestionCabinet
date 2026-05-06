package com.GestionCabinet.GC.Controller;

import com.GestionCabinet.GC.Service.Traitement.AssistanteService;
import com.GestionCabinet.GC.dto.AssistanteDTO;

import com.GestionCabinet.GC.entities.Assistante;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assistantes")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class AssistanteController {
    private final AssistanteService assistanteService;

    @GetMapping
    public ResponseEntity<List<Assistante>> getAll() {
        return ResponseEntity.ok(assistanteService.getAllAssistantes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Assistante> getById(@PathVariable Long id) {
        return ResponseEntity.ok(assistanteService.getAssistanteById(id));
    }

    @PostMapping
    public ResponseEntity<Assistante> create(@RequestBody AssistanteDTO dto) {
        return ResponseEntity.ok(assistanteService.createAssistante(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Assistante> update(@PathVariable Long id,
                                             @RequestBody AssistanteDTO dto) {
        return ResponseEntity.ok(assistanteService.updateAssistante(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        assistanteService.deleteAssistante(id);
        return ResponseEntity.noContent().build();
    }
}