package org.example.Entidades;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Getter
@Setter

public class Departamento implements Serializable {

    private final String nombre;
    private final EspecialidadMedica especialidadMedica;
    private Hospital hospital;
    private List<Medico> medicos = new ArrayList<>();
    private List<Sala> salas = new ArrayList<>();

    public Departamento(String nombre, EspecialidadMedica especialidadMedica){
        this.nombre = validarString(nombre, "El nombre no puede ser nulo");
        this.especialidadMedica = Objects.requireNonNull(especialidadMedica, "La especialidad no puede ser nula");
    }

    public void setHospital(Hospital hospital) {
        if (this.hospital != hospital) {
            if (this.hospital != null) {
                this.hospital.getInternalDepartamentos().remove(this);
            }
            this.hospital = hospital;
            if (hospital != null) {
                hospital.getInternalDepartamentos().add(this);
            }
        }
    }

    public void agregarMedico(Medico medico) {
        if (medico != null && !medicos.contains(medico)) {
            medicos.add(medico);
            medico.setDepartamento(this);
        }
    }

    public Sala crearSala(String numero, String tipo) {
        Sala sala = new Sala(numero, tipo, this);
        salas.add(sala);
        return sala;
    } //La sala no existe sin un departamento es una relacion de dependencia.

    public List<Medico> getMedicos() {
        return Collections.unmodifiableList(medicos);
    }

    public List<Sala> getSalas() {
        return Collections.unmodifiableList(salas);
    }

    private String validarString(String valor, String mensajeError) {
        Objects.requireNonNull(valor, mensajeError);
        if (valor.trim().isEmpty()) {
            throw new IllegalArgumentException(mensajeError);
        }
        return valor;
    }


}
