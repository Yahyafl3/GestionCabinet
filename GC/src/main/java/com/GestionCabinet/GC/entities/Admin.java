package com.GestionCabinet.GC.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@DiscriminatorValue("Admin")
@Data
@EqualsAndHashCode(callSuper=false)
public class Admin extends User {

}