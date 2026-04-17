package org.example.lab2_20206404;

import com.fasterxml.jackson.annotation.JsonTypeId;
import jakarta.persistence.*;
import lombok.Generated;
import lombok.Getter;
import lombok.Setter;

import java.math.BigInteger;

@Getter
@Setter
@Entity
@Table(name="mascotas")
public class MascotasEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable=false)
    private BigInteger id;

    @Column(name = "nombre", nullable=false, length=50)
    private String nombre;

    @Column(name = "especie", nullable=false)
    private String especie;

    @Column(name = "raza", nullable=false, length=50)
    private String raza;

    @Column(name = "edad", nullable=false)
    private Integer edad;

    @Column(name = "nombre_dueno", nullable=false, length=100)
    private String nombre_dueno;

    @Column(name = "telefono", nullable=false, length=20)
    private String telefono;

    @Column(name = "estado", nullable=false, length=1)
    private Integer estado;
}
