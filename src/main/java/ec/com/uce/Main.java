package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.OrdenService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Orden;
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
        private OrdenService ordenService;

        @Override
        public int run(String... args) throws Exception {

        
            String hiloname = Thread.currentThread().getName();
            System.out.println("NOMBRE HILO PRINCIPAL " + hiloname);
            System.out.println("id: " + Thread.currentThread().threadId());

           

          
            Orden orden = new Orden();
            orden.cliente = "Juan Pérez";
            orden.total = 150.50;
            orden.fechaCreacion = LocalDateTime.now();

           
            ordenService.procesarOrdenCompleta(orden);
            return 0;
        }
    }
}