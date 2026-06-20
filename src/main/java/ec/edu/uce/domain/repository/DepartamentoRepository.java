package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Departamento;

public interface DepartamentoRepository {

    public void crearDepartamento(Departamento departamento);
    public Departamento consultarPorId(String id);
}
