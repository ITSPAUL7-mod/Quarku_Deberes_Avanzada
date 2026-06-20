package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Departamento;
import ec.edu.uce.infrastructure.repository.DepartamentoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class DepartamentoService {

    @Inject
    private DepartamentoRepositoryImpl di;

    public void crearDepa(Departamento departamento){

        this.di.crearDepartamento(departamento);
    }

    public Departamento ConsultarDepaPorId(String id){

        return this.di.consultarPorId(id);
    }
}
