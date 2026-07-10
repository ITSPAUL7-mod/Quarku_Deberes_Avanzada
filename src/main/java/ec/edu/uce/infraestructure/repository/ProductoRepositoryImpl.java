package ec.edu.uce.infraestructure.repository;

import java.util.List;

import ec.edu.uce.domain.model.Producto;
import ec.edu.uce.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProductoRepositoryImpl  implements ProductoRepository{

    @Inject
    private EntityManager em;
    @Override
    public void insertar(List<Producto> productos) {
        for (Producto producto : productos) {
            em.persist(producto);
        }
    }

}
