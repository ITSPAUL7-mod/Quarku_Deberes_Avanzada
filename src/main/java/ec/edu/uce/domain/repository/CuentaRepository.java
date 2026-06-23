package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Cuenta;

public interface CuentaRepository {

    public void crearCuenta(Cuenta cuenta);
    public Cuenta buscarcuenta(Integer c);
}
