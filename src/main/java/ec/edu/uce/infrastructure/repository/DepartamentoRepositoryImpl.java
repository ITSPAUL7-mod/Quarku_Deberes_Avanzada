package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Departamento;
import ec.edu.uce.domain.repository.DepartamentoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class DepartamentoRepositoryImpl implements  DepartamentoRepository {

    @Inject
    private EntityManager em;
    @Override
    public void crearDepartamento(Departamento departamento) {
        
        this.em.persist(departamento);
    }

    @Override
    public Departamento consultarPorId(String id) {
        
        return this.em.find(Departamento.class, id);
    }


}
