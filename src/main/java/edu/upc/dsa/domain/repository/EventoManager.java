package edu.upc.dsa.domain.repository;

import edu.upc.dsa.domain.models.Evento;
import edu.upc.dsa.exceptions.BadRequestException;
import edu.upc.dsa.exceptions.ConflictException;
import edu.upc.dsa.exceptions.NotFoundException;

import java.util.List;

public interface EventoManager {

    List<Evento> getEventos();

    void inscribirUsuario(int idEvento, int idUser)
            throws BadRequestException,
            NotFoundException,
            ConflictException;
}