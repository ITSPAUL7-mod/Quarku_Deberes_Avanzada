package uce.edu.pa2.as;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(3)
public class DescuentoEstudiantil implements Descuento {


    @Override
    public double aplicar(double valor) {
        
        System.out.println("Aplicando descuento estudiante");
        return valor * 0.90;
    }

}
