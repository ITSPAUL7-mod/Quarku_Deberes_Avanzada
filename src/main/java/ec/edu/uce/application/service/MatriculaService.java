package ec.edu.uce.application.service;

import java.time.LocalDate;

import ec.edu.uce.domain.model.Comprobante;
import ec.edu.uce.domain.model.Correo;
import ec.edu.uce.domain.model.Historial;
import ec.edu.uce.domain.model.Matricula;
import ec.edu.uce.infraestructure.repository.MatriculaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MatriculaService {

    @Inject
    private MatriculaRepositoryImpl mr;

    @Inject
    private ComprobanteService cs;

    @Inject 
    private CorreoService crs;

    @Inject
    private HistorialService hs;


    @MedirTiempo
    public void guardarMatricula(Matricula matricula) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo MATRICULA:" + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.mr.persist(matricula);

        Comprobante c = new Comprobante();
        c.setMonto(45.50);
        c.setEstado("PAGADO");
        c.setFechaRegistro(LocalDate.now());
        this.cs.guardarComprobante(c);

        Historial h = new Historial();
        h.setPeriodo("2026-2026");
        h.setDetalle("El estudiante se matriculó de forma ordinaria en: " + matricula.getMateria());
        h.setFechaRegistro(LocalDate.now());
        this.hs.guardarHistorial(h);

        Correo correo = new Correo();
        correo.setAsunto("Confirmación de Registro de Matrícula - UCE");
        correo.setDestinatario("psaguas@uce.edu.es");
        correo.setFechaEnvio(LocalDate.now());
        this.crs.guardarCorreo(correo);

    }
}
