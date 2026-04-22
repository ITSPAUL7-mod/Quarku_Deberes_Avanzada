package uce.edu.pa2.db2;

import jakarta.enterprise.context.Dependent;

@Dependent
public class GenerarComprobante {

    public String generar() {
        return "BP-" + System.currentTimeMillis();
    }
}
