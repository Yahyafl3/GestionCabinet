package com.GestionCabinet.GC.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServiceOCR {

    private String extractText;

    @OneToMany(mappedBy = "serviceocr", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ScanCIN> scancin = new ArrayList<>();

    }


