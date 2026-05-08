package uce.edu.pa2.as;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;

@ApplicationScoped
public class LibroService {

    @Inject
    private Notificador notificador;

    @Inject
    private Instance<Descuento> descuentos;

    @ValidarLibro
    public void vender(Libro libro) {

    System.out.println("Vendiendo libro: " + libro.getTitulo());
    System.out.println("Autor: " + libro.getAutor());

    double precio = libro.getPrecio();

    System.out.printf("Precio original: %.2f%n", precio);

    for (Descuento d : descuentos) {

        double antes = precio;

        precio = d.aplicar(precio);

        System.out.printf(
            "Precio antes descuento: %.2f -> después: %.2f%n",
            antes,
            precio
        );
    }

    System.out.printf("Precio final: %.2f%n", precio);

    notificador.enviar("Libro vendido correctamente");
}
}