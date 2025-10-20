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

public class Hospital implements Serializable {
    private final String nombre;
    private final String direccion;
    private final String telefono;
    private final List<Departamento> departamentos = new ArrayList<>();
    private final List<Paciente> pacientes = new ArrayList<>();

    public Hospital(String nombre, String direccion, String telefono){
        this.nombre = validarString(nombre, "El nombre no puede ser nulo");
        this.direccion = validarString(direccion, "La direccion no puede ser nula");
        this.telefono = validarString(telefono, "El telefono no puede ser nulo");
    }

    public void agregarDepartamento(Departamento departamento) throws CitaException {
        if (departamento == null) {
            throw new CitaException("No se puede agregar un departamento nulo al hospital " + this.nombre);
        }
        if (departamentos.contains(departamento)) {
            throw new CitaException("El departamento '" + departamento.getNombre() + "' ya pertenece al hospital " + this.nombre);
        }
        departamentos.add(departamento);
        departamento.setHospital(this);
    }


    public void agregarPaciente(Paciente paciente) {
        if (paciente != null && !pacientes.contains(paciente)) {
            pacientes.add(paciente);
            paciente.setHospital(this);
        }
    }

    public List<Departamento> getInternalDepartamentos() {
        return departamentos;
    }

    public List<Paciente> getInternalPacientes() {
        return Collections.unmodifiableList(pacientes);
    }

    private String validarString(String valor, String mensajeError) {
        Objects.requireNonNull(valor, mensajeError);
        if (valor.trim().isEmpty()) {
            throw new IllegalArgumentException(mensajeError);
        }
        return valor;
    }

    @Override
    public String toString() {
        return "Hospital{" +
                "nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
