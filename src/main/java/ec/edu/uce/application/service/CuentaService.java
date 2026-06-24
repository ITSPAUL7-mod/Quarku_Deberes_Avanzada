package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Cuenta;
import ec.edu.uce.domain.repository.CuentaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CuentaService {

    @Inject
    private CuentaRepository cr;

    public void crear(Cuenta cuenta) {

        cr.crearCuenta(cuenta);

    }

    public Cuenta buscarCuenta(Integer C) {

        return this.cr.buscarcuenta(C);

    }

}
