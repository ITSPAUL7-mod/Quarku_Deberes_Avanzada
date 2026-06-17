package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.model.TarjetaAcceso;
import ec.edu.uce.infrastructure.repository.TarjetaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class TarjetaService {

    @Inject
    private TarjetaRepositoryImpl tm;

    @Transactional
    public void añadirTarjeta(TarjetaAcceso acceso){

        this.tm.Asignar_Tarjeta_Profesor(acceso);

    }
}
