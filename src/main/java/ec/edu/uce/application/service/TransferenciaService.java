package ec.edu.uce.application.service;

import java.math.BigDecimal;

import ec.edu.uce.infrastructure.repository.TransferenciaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class TransferenciaService {

    @Inject 
    private TransferenciaRepositoryImpl ti;

    public void envio(Integer c1, Integer c2, BigDecimal monto){

        this.ti.realizarTransferencia(c1, c2, monto);

    } 

}
