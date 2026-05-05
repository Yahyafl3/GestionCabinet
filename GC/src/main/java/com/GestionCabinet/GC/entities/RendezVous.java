package com.GestionCabinet.GC.entities;
import com.GestionCabinet.GC.enumration.StatutRendezvous;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RendezVous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    private LocalTime heure;
    @Enumerated(EnumType.STRING)
    private StatutRendezvous statut;
    private String motif;

  @ManyToOne
  @JoinColumn(name = "assistante_id")
    private Assistante assistante;

  @ManyToOne
  @JoinColumn(name = "patient_id")
    private Patient patient;

}
