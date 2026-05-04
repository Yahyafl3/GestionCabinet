package com.GestionCabinet.GC.Service.Traitement;

import com.GestionCabinet.GC.dto.DentisteDTO;
import com.GestionCabinet.GC.entities.Dentiste;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface DentisteService {
    Dentiste createDentiste(DentisteDTO dto) ;
    DentisteDTO getDentisteById(Long id) ;
    List<DentisteDTO> getAllDentistes() ;
    DentisteDTO updateDentiste(Long id, DentisteDTO dto) ;
    void deleteDentiste(Long id) ;
}
