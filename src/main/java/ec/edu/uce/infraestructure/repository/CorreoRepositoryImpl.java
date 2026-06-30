package ec.edu.uce.infraestructure.repository;

import ec.edu.uce.domain.model.Correo;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CorreoRepositoryImpl implements PanacheRepositoryBase<Correo, Integer>{

}
