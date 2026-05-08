package uce.edu.pa2.as;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(1)
public class DescuentoPrimera implements Descuento {

    @Override
    public double aplicar(double valor) {

        System.out.println("Aplicando descuento primera compra 5%");

        return valor * 0.95;
    }

}
