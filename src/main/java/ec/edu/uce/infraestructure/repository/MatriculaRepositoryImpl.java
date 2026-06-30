package ec.edu.uce.infraestructure.repository;

import ec.edu.uce.domain.model.Matricula;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MatriculaRepositoryImpl implements PanacheRepositoryBase<Matricula, Integer>{

}
