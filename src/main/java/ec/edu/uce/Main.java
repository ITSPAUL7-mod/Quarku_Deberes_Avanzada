package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.DepartamentoService;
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

        @Inject
        private DepartamentoService ds;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexion con la basee Postgres!!!");
/* 
            //1 Profesor tiene 2 departamentos
            Profesor profesor = new Profesor();
            profesor.setCedula("1725421568");
            profesor.setNombrecompleto("Juan Garcia");
            profesor.setGenero("M");
            profesor.setTitulo("Tecnologo");
            profesor.setFechaInicioLaboral(LocalDate.now());
            profesor.setSalario(1500.0);

            Departamento d1 = new Departamento();
            d1.setNombre("Física");
            d1.setFacultad("Ingenieria Civil");

            Departamento d2 = new Departamento();
            d2.setNombre("Matemáticas");
            d2.setFacultad("Ingenieria Mecatronica");

            List<Departamento> departamentos = new ArrayList<>();
            departamentos.add(d1);
            departamentos.add(d2);

            profesor.setDepartamentos(departamentos);

            ps.guardar(profesor);
*/
/* 
            //2) 2 Profesores en 1 departamento
            Departamento d3 = new Departamento();
            d3.setNombre("Odontologia");
            d3.setFacultad("Facultad de odontologia");

            Profesor profesor = new Profesor();
            profesor.setCedula("17025423223");
            profesor.setNombrecompleto("Emily Cortez");
            profesor.setGenero("F");
            profesor.setTitulo("Odontologa");
            profesor.setFechaInicioLaboral(LocalDate.now());
            profesor.setSalario(3500.0);
            profesor.setDepartamentos(List.of(d3));

            Profesor profesor1 = new Profesor();
            profesor1.setCedula("17245454545");
            profesor1.setNombrecompleto("Jenny Orlando");
            profesor1.setGenero("F");
            profesor1.setTitulo("Odontologa");
            profesor1.setFechaInicioLaboral(LocalDate.now());
            profesor1.setSalario(4500.0);
            profesor1.setDepartamentos(List.of(d3));


            List<Profesor> profesores = new ArrayList<>();
            profesores.add(profesor);
            profesores.add(profesor1);

            d3.setProfesores(profesores);

            ds.crearDepa(d3);
*/

            System.out.println("Consultar el Departamento por ID");
            Departamento d = ds.ConsultarDepaPorId("6");
            System.out.println(d);
            System.out.println("Profesores de ese Departamento");
           
            for(Profesor p : d.getProfesores()){
                System.out.println(p);
            }

            System.out.println("Consultando Profesor por id");
            Profesor p = ps.buscarPorId(15);
            System.out.println(p);

            System.out.println("Departamentos del Profesor");
            for(Departamento d1: p.getDepartamentos()){
                System.out.println(d1);

            }


            return 0;
        }
    }
}