package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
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
        private FacturaService facturaService;

        @Inject
        private MailService mailService;

        @Inject
        private ReporteService reporteService;

        @Override
        public int run(String... args) throws Exception {

            String hiloname = Thread.currentThread().getName();
            System.out.println("NOMBRE HILO " + hiloname);
            System.out.println("id: " + Thread.currentThread().threadId());

            System.out.println("NUEVO PROYECTO TEST");

            Factura factura = new Factura();
            factura.setFecha(LocalDate.of(1998, 2, 5));
            factura.setNumero("09987565412");
            factura.setRuc("1726520495001");

            facturaService.guardar(factura);

            Factura fact = facturaService.buscarPorId(1);
            System.out.println("Factura: " + fact.getNumero());

            Mail mail = new Mail();
            mail.setRemitente("admin@uce.edu.ec");
            mail.setDestinatario("estudiante@uce.edu.ec");
            mail.setAsunto("Prueba");
            mail.setContenido("Mensaje de prueba");
            mail.setFechaEnvio(LocalDateTime.now());

            mailService.guardar(mail);

            Reporte reporte = new Reporte();
            reporte.setTitulo("Reporte Mensual");
            reporte.setDescripcion("Reporte de actividades");
            reporte.setAutor("Richard Gonzaga");
            reporte.setFecha(LocalDate.now());
            reporte.setEstado("Generado");

            reporteService.guardar(reporte);

            Reporte repBuscado = reporteService.buscarPorId(1);
            System.out.println("Tipo de Reporte por Id: " + repBuscado.getTitulo());

            Mail mailBuscado = mailService.buscarPorId(1);
            System.out.println("Asunto por id: " + mailBuscado.getAsunto());

            return 0;
        }
    }
}