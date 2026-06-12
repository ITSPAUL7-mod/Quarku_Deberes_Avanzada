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

    public void Asignar_Tarjeta(Integer id) {

        Profesor profesor = em.find(Profesor.class, id);

        if (profesor == null) {
            throw new RuntimeException("Profesor no encontrado");
        }

        TarjetaAcceso tarjeta = new TarjetaAcceso();

        tarjeta.setCodigoHexadecimal(
                UUID.randomUUID().toString().substring(0, 8));

        tarjeta.setFechaEmision(LocalDate.now());

        tarjeta.setActiva(true);

        tarjeta.setProfesor(profesor);

        em.persist(tarjeta);

        System.out.println("=================================");
        System.out.println("TARJETA ASIGNADA CORRECTAMENTE");
        System.out.println("Profesor: " + profesor.getNombrecompleto());
        System.out.println("Cédula: " + profesor.getCedula());
        System.out.println("Código tarjeta: " + tarjeta.getCodigoHexadecimal());
        System.out.println("Fecha emisión: " + tarjeta.getFechaEmision());
        System.out.println("=================================");

    }
}
