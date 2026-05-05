package com.GestionCabinet.GC.Controller;

import com.GestionCabinet.GC.Service.Traitement.DentisteService;
import com.GestionCabinet.GC.dto.DentisteDTO;
import com.GestionCabinet.GC.entities.Dentiste;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dentistes")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class DentisteController {
    private final DentisteService dentisteService;

    @GetMapping
    public ResponseEntity<List<DentisteDTO>> getAll() {
        return ResponseEntity.ok(dentisteService.getAllDentistes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DentisteDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(dentisteService.getDentisteById(id));
    }

    @PostMapping
    public ResponseEntity<Dentiste> create(@RequestBody DentisteDTO dto) {
        return ResponseEntity.ok(dentisteService.createDentiste(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DentisteDTO> update(@PathVariable Long id,
                                              @RequestBody DentisteDTO dto) {
        return ResponseEntity.ok(dentisteService.updateDentiste(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        dentisteService.deleteDentiste(id);
        return ResponseEntity.noContent().build();
    }
}
