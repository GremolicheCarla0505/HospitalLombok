package org.example.Entidades;


import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Getter
@Setter

public class Medico extends Persona implements Serializable {
    private final Matricula matricula;
    private final EspecialidadMedica especialidadMedica; //Entonces un medico solo puede ejercer
    //Una unica especialidad medica?
    private Departamento departamento;
    private final List<Cita> citas = new ArrayList<>();

    public Medico(String nombre, String apellido, String dni, LocalDate fechaNacimiento, TipoSangre tipoSangre, String numeroMatricula, EspecialidadMedica especialidadMedica){
        super(nombre,apellido,dni,fechaNacimiento,tipoSangre);
        this.matricula = new Matricula(numeroMatricula);
        this.especialidadMedica = Objects.requireNonNull(especialidadMedica, "La especialidad no puede ser nula");;
    }

    public void setDepartamento(Departamento departamento) {
        if (this.departamento != departamento) {
            this.departamento = departamento;
        }
    }

    public void addCita(Cita cita) {
        this.citas.add(cita);
    }
    public List<Cita> getCitas() {
        return Collections.unmodifiableList(new ArrayList<>(citas));
    }



    @Override
    public String toString() {
        return "Medico{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", especialidad=" + especialidadMedica.getDescripcion() +
                ", matricula=" + matricula.getNumero() +
                '}';
    }

}
