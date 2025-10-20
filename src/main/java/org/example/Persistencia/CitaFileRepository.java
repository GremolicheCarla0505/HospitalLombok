package org.example.Persistencia;
import org.example.Entidades.Cita;
import lombok.Getter;
import lombok.Setter;
import org.example.Entidades.Medico;
import org.example.Entidades.Paciente;
import org.example.Entidades.Sala;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Getter
@Setter

public class CitaFileRepository implements Repository<Cita>{

    @Override
    public void guardar(List<Cita> citas, String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Cita cita : citas) {
                writer.write(cita.toCsvString());
                writer.newLine();
            }
        }
    }

    @Override
    public List<Cita> cargar(String filename) throws IOException {
        throw new UnsupportedOperationException(
                "Este método no está soportado. Use cargar(filename, pacientes, medicos, salas) en su lugar."
        );
    }

    public List<Cita> cargar(String filename,
                             Map<String, Paciente> pacientes,
                             Map<String, Medico> medicos,
                             Map<String, Sala> salas) throws IOException {
        List<Cita> citas = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Cita cita = Cita.fromCsvString(line, pacientes, medicos, salas);
                citas.add(cita);
            }
        }
        return citas;
    }



}