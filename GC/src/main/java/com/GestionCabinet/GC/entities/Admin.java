package com.GestionCabinet.GC.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("Admin")
@AllArgsConstructor
@Data
public class Admin extends User {

}
