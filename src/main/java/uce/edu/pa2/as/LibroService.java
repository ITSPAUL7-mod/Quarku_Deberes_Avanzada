package uce.edu.pa2.as;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class LibroService {

    @Inject
    private Notificador notificador;

    public void vender(Libro libro) {
        System.out.println("Vendiendo libro: " + libro.getTitulo());
        System.out.println("Precio: " + libro.getPrecio());

        notificador.enviar("Libro vendido correctamente");
    }
}