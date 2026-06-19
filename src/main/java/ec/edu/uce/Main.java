package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.application.service.TarjetaService;
import ec.edu.uce.domain.model.Departamento;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.model.TarjetaAcceso;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private ProfesorService ps;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexion con la basee Postgres!!!");
            Profesor profesor = new Profesor();

            profesor.setCedula("1727675432");
            profesor.setNombrecompleto("Pedro Moncayo");
            profesor.setGenero("M");
            profesor.setTitulo("Ingeniero Físico Nuclear");
            profesor.setFechaInicioLaboral(LocalDate.now());
            profesor.setSalario(5500.0);

            List<Profesor> profesores = new ArrayList<>();
            profesores.add(profesor);

            Departamento d1 = new Departamento();
            d1.setNombre("Física");
            d1.setFacultad("Ingenieria Civil");
            d1.setProfesores(profesores);

            Departamento d2 = new Departamento();
            d2.setNombre("Matemáticas");
            d2.setFacultad("Ingenieria Mecatronica");
            d2.setProfesores(profesores);



            List<Departamento> departamentos = new ArrayList<>();

            departamentos.add(d1);
            departamentos.add(d2);

            profesor.setDepartamentos(departamentos);

            ps.guardar(profesor);

            return 0;
        }
    }
}