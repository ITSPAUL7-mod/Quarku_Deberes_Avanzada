package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.application.service.FacturaService;
import ec.edu.uce.application.service.MailService;
import ec.edu.uce.application.service.ReporteService;
import ec.edu.uce.domain.model.Mail;
import ec.edu.uce.domain.model.Reporte;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private FacturaService fs;

        @Inject
        private MailService ms;

        @Inject
        private ReporteService rs;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexión a la base de datos POSTGRES!");

            Mail m1 = new Mail();
            m1.setDestinatario("juan.perez@gmail.com");
            m1.setAsunto("Envío de Reporte");
            m1.setMensaje("Adjunto encontrará el reporte solicitado.");
            m1.setFechaenvio(LocalDate.now());

            //ms.guardarMail(m1);

            Mail m2 = ms.buscarMailPorId(1);
            System.out.println(m2);

            Reporte r1 = new Reporte();
            r1.setTitulo("Reporte de Ventas");
            r1.setDescripcion("Reporte correspondiente al mes de junio.");
            r1.setFecha(LocalDate.now());
            r1.setFormato("PDF");

            //rs.guardarReporte(r1);
            Reporte r2 = rs.buscarReporteporId(1);
            System.out.println(r2);

            return 0;
        }
    }
}