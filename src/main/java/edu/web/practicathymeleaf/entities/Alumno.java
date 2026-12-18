package edu.web.practicathymeleaf.entities;

import java.sql.Timestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Alumno {
	

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String primerApellido;
    private String segundoApellido;
    private Timestamp fechaNacimiento;
    private String documentoIdentidad;


public Alumno() {
}

public Alumno(String nombre, String primerApellido, String segundoApellido,
        Timestamp fechaNacimiento, String documentoIdentidad) {
    this.nombre = nombre;
    this.primerApellido = primerApellido;
    this.segundoApellido = segundoApellido;
    this.fechaNacimiento = fechaNacimiento;
    this.documentoIdentidad = documentoIdentidad;
}

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getNombre() {
    return nombre;
}

public void setNombre(String nombre) {
    this.nombre = nombre;
}

public String getPrimerApellido() {
    return primerApellido;
}

public void setPrimerApellido(String primerApellido) {
    this.primerApellido = primerApellido;
}

public String getSegundoApellido() {
    return segundoApellido;
}

public void setSegundoApellido(String segundoApellido) {
    this.segundoApellido = segundoApellido;
}

public Timestamp getFechaNacimiento() {
    return fechaNacimiento;
}

public void setFechaNacimiento(Timestamp fechaNacimiento) {
    this.fechaNacimiento = fechaNacimiento;
}

public String getDocumentoIdentidad() {
    return documentoIdentidad;
}

public void setDocumentoIdentidad(String documentoIdentidad) {
    this.documentoIdentidad = documentoIdentidad;
}
}
