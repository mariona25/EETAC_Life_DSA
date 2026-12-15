package edu.upc.dsa.domain.repository;

import edu.upc.dsa.domain.models.Asistente;
import javax.ws.rs.NotFoundException;
import java.util.List;

public interface AsistentesManager {
    List<Asistente> getAsistentes(int idEvento) throws NotFoundException;
    void eliminarAsistente(int idEvento, int idUser) throws NotFoundException;
}