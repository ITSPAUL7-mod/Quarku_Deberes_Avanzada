package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Producto;
import io.quarkus.narayana.jta.QuarkusTransaction;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

@ApplicationScoped
public class ProductoService {

    @Inject
    AuditoriaService auditoriaService;
@Inject
EntityManager em;

@Transactional
public void guardarListadeProductoSecuencial(List<Producto> listar) {

    int i = 0;

    for (Producto p : listar) {
        p.persist();

        if (++i % 1000 == 0) {
            em.flush();
            em.clear();
        }
    }
}

    @Auditar
    public void guardarListadeProductosParalela(List<Producto> listar) {
        Instant start = Instant.now();
        System.out.println("🚀 Iniciando inserción PARALELA de " + listar.size() + " registros...");

        listar.parallelStream().forEach(rep -> {
            try {
                QuarkusTransaction.requiringNew().run(() -> { 
                    rep.persist();
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        Instant end = Instant.now();
        long duration = Duration.between(start, end).toMillis();
        System.out.println("✅ PARALELA FINALIZADA - Tiempo total: " + duration + " ms");
    }
}