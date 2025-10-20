package org.example.Persistencia;


import java.io.IOException;
import java.util.List;

public interface Repository<T> {
    void guardar(List<T> elementos, String filename) throws IOException;
    List<T> cargar(String filename) throws IOException;

}
