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
            
            for (int i = 1; i <= 500; i++) {
                Producto p = new Producto();
                p.setNombre("Producto Modelo " + i);
                p.setPrecio(10.0 + (i * 0.5)); 
                p.setStock(i * 2);
                p.setCategoria("Categoría General");
                
                listaProductos.add(p);
            }

            System.out.println("Enviando 500 productos al servicio...");
            this.productoService.guardarListaDeProductos(listaProductos);
            System.out.println("¡Inserción de 500 productos finalizada con éxito!");

            return 0;
        }
    }
}