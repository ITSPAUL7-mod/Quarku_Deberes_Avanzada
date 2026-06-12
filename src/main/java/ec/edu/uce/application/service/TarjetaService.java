package ec.edu.uce.application.service;

import ec.edu.uce.infrastructure.repository.TarjetaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class TarjetaService {

    @Inject
    private TarjetaRepositoryImpl tm;
    public void añadirTarjeta(Integer id){

        this.tm.Asignar_Tarjeta(id);
    }
}
