package ec.edu.uce.infrastructure.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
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
        TypedQuery<Profesor> query = em.createQuery("SELECT p FROM Profesor p WHERE p.titulo = :titulo1",
                Profesor.class);
        query.setParameter("titulo1", titulo);
        return query.getResultList();
    }

    @Override
    public List<Profesor> seleccionarProfesorPorSalario(Double salario) {
        TypedQuery<Profesor> query = em.createQuery("SELECT p FROM Profesor p WHERE p.salario < :salario1",
                Profesor.class);
        query.setParameter("salario1", salario);
        return query.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorGenero(String genero) {
        Query query = (Query) this.em.createNamedQuery("Profesor.buscarPorGenero");
        query.setParameter("genero", genero);
        return (List<Profesor>) query.getResultList();

    }

    @Override
    public List<Profesor> seleccionarPorGeneroTyped(String genero) {
        TypedQuery<Profesor> query = this.em.createNamedQuery("Profesor.buscarPorGenero", Profesor.class);
        query.setParameter("genero", genero);
        return query.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        TypedQuery<Profesor> query = this.em.createNamedQuery("Profesor.buscarPorRangoFechaInicioLaboral",
                Profesor.class);
        query.setParameter("inicio", fechaInicio);
        query.setParameter("fin", fechaFin);
        return query.getResultList();
    }

    @Override
    public Long seleccionarContar() {
        TypedQuery<Long> query = this.em.createNamedQuery("Profesor.contar", Long.class);
        return query.getSingleResult();
    }

    // NativeQuery
    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarPorNombreCompletoNative(String nombre) {

        Query query = this.em.createNativeQuery("SELECT * FROM profesor WHERE prof_nombre_completo LIKE :nombre",
                Profesor.class);
        query.setParameter("nombre", "%" + nombre + "%");
        return query.getResultList();

    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarPorCedulaNative(String cedula) {

        Query query = this.em.createNativeQuery("SELECT * FROM profesor WHERE prof_cedula = :cedula", Profesor.class);
        query.setParameter("cedula", cedula);
        return query.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarPorSalarioNative(Double salario) {
        Query query = this.em.createNativeQuery("SELECT * FROM profesor WHERE prof_salario < :salario", Profesor.class);
        query.setParameter("salario", salario);
        return query.getResultList();
    }

    @Override
    public List<Profesor> seleccionarProfesorCriteria() {
       
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> query = cb.createQuery(Profesor.class);
        Root<Profesor> root = query.from(Profesor.class);
        query.select(root);

        TypedQuery<Profesor> query1 = this.em.createQuery(query);
        return query1.getResultList();

    }

    @Override
    public List<Profesor> seleccionarPorNombreCriteria(String nombre) {
        
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> query = cb.createQuery(Profesor.class);
        Root<Profesor> root = query.from(Profesor.class);
        Predicate p1 = cb.equal(root.get("nombrecompleto"), nombre);
        query.select(root).where(p1);
        TypedQuery<Profesor> query1 = this.em.createQuery(query);
        return query1.getResultList();

    }

    @Override
    public List<Profesor> seleccionarDinamicoCriteria(String nombre, String cedula) {
        
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> query = cb.createQuery(Profesor.class);
        Root<Profesor> root = query.from(Profesor.class);

        List<Predicate> condiciones = new ArrayList<>();


        if(nombre != null){
            Predicate p1 = cb.equal(root.get("nombrecompleto"), nombre);
            condiciones.add(p1);
        }

        if (cedula != null) {
            Predicate p2 = cb.equal(root.get("cedula"), cedula);
            condiciones.add(p2);
        }

        query.select(root).where(condiciones.toArray(new Predicate[0]));
        TypedQuery<Profesor> query1 = this.em.createQuery(query);
        return query1.getResultList();

    }

}