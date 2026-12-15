package edu.upc.dsa.domain.repository;

import edu.upc.dsa.domain.models.Evento;
import edu.upc.dsa.exceptions.BadRequestException;
import edu.upc.dsa.exceptions.ConflictException;
import edu.upc.dsa.exceptions.NotFoundException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;

public class EventoManagerImpl implements EventoManager {

    private static EventoManager instance;

    private static final Logger logger =
            Logger.getLogger(EventoManagerImpl.class);

    private List<Evento> eventos;
    private Map<Integer, Set<Integer>> inscripciones;

    private EventoManagerImpl() {

        this.eventos = new ArrayList<>();
        this.inscripciones = new HashMap<>();

        eventos.add(new Evento(
                1,
                "Presentació Nova Temporada",
                "Descobreix els nous mapes i continguts del joc.",
                "/eventos/temporada.png",
                "2026-12-20",
                "2026-12-22"
        ));

        eventos.add(new Evento(
                2,
                "Torneig d'Hivern",
                "Competeix amb altres jugadors de la comunitat.",
                "/eventos/torneig.png",
                "2026-12-27",
                "2026-12-30"
        ));

        eventos.add(new Evento(
                3,
                "Llançament de noves Skins",
                "Presentació de les noves skins exclusives.",
                "/eventos/skins.png",
                "2027-01-05",
                "2027-01-07"
        ));

        for (Evento evento : eventos) {
            inscripciones.put(
                    evento.getIdEvento(), new HashSet<>());
        }
    }

    public static synchronized EventoManager getInstance() {

        if (instance == null) {
            instance = new EventoManagerImpl();
        }

        return instance;
    }

    @Override
    public List<Evento> getEventos() {

        logger.info("Consultant cataleg d'esdeveniments");

        return new ArrayList<>(eventos);
    }

    @Override
    public synchronized void inscribirUsuario(
            int idEvento, int idUser)
            throws BadRequestException,
            NotFoundException,
            ConflictException {

        if (idUser <= 0) {
            throw new BadRequestException(
                    "Identificador d'usuari no valid");
        }

        Set<Integer> asistentes = inscripciones.get(idEvento);

        if (asistentes == null) {
            throw new NotFoundException(
                    "Esdeveniment no trobat");
        }

        if (!asistentes.add(idUser)) {
            throw new ConflictException(
                    "L'usuari ja esta inscrit");
        }

        logger.info("Usuari " + idUser
                + " inscrit a l'esdeveniment " + idEvento
                + ". Total assistents: " + asistentes.size());
    }
}