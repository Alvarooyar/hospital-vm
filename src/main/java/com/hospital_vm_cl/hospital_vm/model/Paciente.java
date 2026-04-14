package com.hospital_vm_cl.hospital_vm.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
//nombre de la tabla
@Table(name="paciente")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name="run",nullable = false)
    private String run; //ejeplo de que poner: 99.999.999-9
    @Column(name="nombres",nullable = false,length = 100)
    private String nombres; // primer y segundo nombre
    @Column(name="apellidos",nullable = false,length = 100)
    private String apellidos; // apellido paterno y materno
    @Column(name="fecha_nacimiento",nullable = false)
    private String fecha_nacimiento; // ejemplo:29/11/2004
    @Column(name = "correo",nullable = false)
    private String correo;
}
