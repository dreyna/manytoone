package com.example.many_one.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "alumnos")
public class Alumno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull(message = "Debe ingresarse los nombres")
    private String nombres;
    @NotNull(message = "Debe ingresarse los apellidos")
    private String apellidos;

    //Se define la relación de Muchos a Uno
    @NotNull
    @ManyToOne
    @JoinColumn(name = "escuela_id")
    private Escuela escuela;

}
