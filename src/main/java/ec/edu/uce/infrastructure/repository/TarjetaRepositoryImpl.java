package ec.edu.uce.infrastructure.repository;

import java.time.LocalDate;
import java.util.UUID;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.model.TarjetaAcceso;
import ec.edu.uce.domain.repository.TarjetaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TarjetaRepositoryImpl implements TarjetaRepository {

    @Inject
    private EntityManager em;


    @Override
    public void Asignar_Tarjeta_Profesor(TarjetaAcceso acceso) {
        
        this.em.persist(acceso);
    }
}
