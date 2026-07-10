package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Producto;
import ec.edu.uce.infraestructure.repository.ProductoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProductoService {

    @Inject
    private ProductoRepositoryImpl repository;

    @Auditar
    public void guardarListaDeProductos(List<Producto> productos) {
        this.repository.insertar(productos);
    }
}
