package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Service.Traitement.DentisteService;
import com.GestionCabinet.GC.dto.DentisteDTO;
import com.GestionCabinet.GC.entities.Dentiste;
import lombok.RequiredArgsConstructor;

import java.util.List;
@RequiredArgsConstructor
public class DentisteServiceImpl implements DentisteService {
    private final DentisteService dentisteService;
    @Override
    public Dentiste createDentiste(DentisteDTO dto) {
        return null;
    }

    @Override
    public DentisteDTO getDentisteById(Long id) {
        return null;
    }

    @Override
    public List<DentisteDTO> getAllDentistes() {
        return List.of();
    }

    @Override
    public DentisteDTO updateDentiste(Long id, DentisteDTO dto) {
        return null;
    }

    @Override
    public void deleteDentiste(Long id) {

    }
}
