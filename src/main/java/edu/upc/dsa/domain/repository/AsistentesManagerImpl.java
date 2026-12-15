package edu.upc.dsa.domain.repository;

import edu.upc.dsa.domain.models.Asistente;
import org.apache.log4j.Logger;

import javax.ws.rs.NotFoundException;
import java.util.*;

public class AsistentesManagerImpl implements AsistentesManager {
    // Trazas Log4j (prohibido usar System.out.println)
    private static final Logger logger = Logger.getLogger(AsistentesManagerImpl.class);

    // Instancia única (Patrón Singleton)
    private static AsistentesManagerImpl instance;

    // Mapa en memoria: clave = idEvento, valor = lista de asistentes inscritos
    private final Map<Integer, List<Asistente>> inscripcionesPorEvento;

    // Constructor privado para garantizar el Singleton
    private AsistentesManagerImpl() {
        this.inscripcionesPorEvento = new HashMap<>();

        // Datos dummy iniciales para probar el Evento 1
        List<Asistente> evento1 = new ArrayList<>();
        evento1.add(new Asistente(1, "Sara", "Osorio Canchachi", "/img.png"));
        evento1.add(new Asistente(2, "Miguel Ángel", "Martínez", "/img.png"));
        evento1.add(new Asistente(3, "Mariona", "García Marsal", "/img.png"));
        evento1.add(new Asistente(4, "Guillem", "Crespí Terrasa", "/img.png"));
        this.inscripcionesPorEvento.put(1, evento1);

        // Datos dummy iniciales para probar el Evento 2
        List<Asistente> evento2 = new ArrayList<>();
        evento2.add(new Asistente(2, "Miguel Ángel", "Martínez", "/img.png"));
        evento2.add(new Asistente(5, "Laura", "Vidal Serra", "/img.png"));
        this.inscripcionesPorEvento.put(2, evento2);
    }

    // Método público estático para obtener la instancia Singleton
    public static synchronized AsistentesManagerImpl getInstance() {
        if (instance == null) {
            instance = new AsistentesManagerImpl();
        }
        return instance;
    }

    @Override
    public synchronized List<Asistente> getAsistentes(int idEvento) throws NotFoundException {
        logger.info("Entrando en getAsistentes con idEvento: " + idEvento);

        if (!this.inscripcionesPorEvento.containsKey(idEvento)) {
            logger.error("Evento no encontrado: " + idEvento);
            throw new NotFoundException("L'esdeveniment no existeix");
        }

        List<Asistente> resultado = new ArrayList<>(this.inscripcionesPorEvento.get(idEvento));
        logger.info("Saliendo de getAsistentes con " + resultado.size() + " asistentes");
        return resultado;
    }

    @Override
    public synchronized void eliminarAsistente(int idEvento, int idUser) throws NotFoundException {
        logger.info("Entrando en eliminarAsistente con idEvento: " + idEvento + ", idUser: " + idUser);

        List<Asistente> lista = this.inscripcionesPorEvento.get(idEvento);
        if (lista == null) {
            logger.error("Evento no encontrado al intentar eliminar asistente: " + idEvento);
            throw new NotFoundException("L'esdeveniment no existeix");
        }

        boolean eliminado = lista.removeIf(a -> a.getIdUser() == idUser);
        if (!eliminado) {
            logger.error("Usuario " + idUser + " no encontrado en el evento " + idEvento);
            throw new NotFoundException("L'usuari no està inscrit a aquest esdeveniment");
        }

        logger.info("Saliendo de eliminarAsistente. Usuario " + idUser + " eliminado. Restantes: " + lista.size());
    }
}