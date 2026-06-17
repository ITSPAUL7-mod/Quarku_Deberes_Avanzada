package ec.edu.uce;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.application.service.TarjetaService;
import ec.edu.uce.domain.model.Estudiante;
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
        private ProfesorService profesorService;

        @Inject
        private TarjetaService ts;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexion con la basee Postgres!!!");

            Profesor p = new Profesor();
            p.setCedula("1727678991");
            p.setGenero("M");
            p.setNombrecompleto("Patricio Valladares");
            p.setFechaInicioLaboral(LocalDate.of(2020, 12, 10));

            TarjetaAcceso t = new TarjetaAcceso();
            t.setCodigoHexadecimal("dhjfkgoiu124");
            t.setFechaEmision(LocalDate.now());
            t.setActiva(true);

            t.setProfesor(p);

            ts.añadirTarjeta(t);

            return 0;
        }
    }
}