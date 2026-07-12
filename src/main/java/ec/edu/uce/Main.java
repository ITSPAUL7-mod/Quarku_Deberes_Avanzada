package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.ProductoService;
import ec.edu.uce.application.service.ReporteService;
import ec.edu.uce.domain.model.Producto;
import ec.edu.uce.domain.model.Reporte;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private ProductoService productoService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Generando 500 productos...");
            List<Producto> listaProductos = new ArrayList<>();

            for (int i = 1; i <= 500000; i++) {
                Producto p = new Producto();
                p.setNombre("Producto Modelo " + i);
                p.setPrecio(10.0 + (i * 0.5));
                p.setStock(i * 2);
                p.setCategoria("Categoría General");

                listaProductos.add(p);
            }

            // this.productoService.guardarListadeProductosParalela(listaProductos);
            // System.out.println("Inserccion de 500000 productos por PARALELSTREAM");
            long inicio = System.currentTimeMillis();

            System.out.println("Antes de guardar");

            productoService.guardarListadeProductosParalela(listaProductos);

            System.out.println("Después de guardar");

            long fin = System.currentTimeMillis();

            System.out.println("Tiempo: " + (fin - inicio) + " ms");

            return 0;
        }
    }
}