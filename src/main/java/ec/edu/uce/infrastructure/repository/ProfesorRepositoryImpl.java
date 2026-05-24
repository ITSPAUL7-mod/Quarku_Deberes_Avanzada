package ec.edu.uce.infrastructure.repository;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crear(Profesor profesor) {
        
        this.em.persist(profesor);
    }

    @Override
    public Profesor seleccionar(Integer id) {
       
        return this.em.find(Profesor.class, id);
    }

    @Override
    public void actualizar(Profesor profesor) {
    
        this.em.merge(profesor);
    }

    @Override
    public void eliminar(Integer id) {
    
        this.em.remove(this.seleccionar(id));
    }

    @Override
    public List<Profesor> seleccionarProfesor() {
        
        TypedQuery<Profesor> query = em.createQuery("SELECT p FROM Profesor p", Profesor.class);
        return query.getResultList();
    }

    @Override
    public List<Profesor> seleccionarProfesorPorTitulo(String titulo) {
        TypedQuery<Profesor> query = em.createQuery("SELECT p FROM Profesor p WHERE p.titulo = :titulo1", Profesor.class);
        query.setParameter("titulo1", titulo);
        return query.getResultList();
    }

    @Override
    public List<Profesor> seleccionarProfesorPorSalario(Double salario) {
        TypedQuery<Profesor> query = em.createQuery("SELECT p FROM Profesor p WHERE p.salario < :salario1", Profesor.class);
        query.setParameter("salario1", salario);
        return query.getResultList();
    }

    


}
