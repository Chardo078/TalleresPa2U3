package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.com.uce.application.service.EstudianteService;
import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.FacturaServiceCompletableFuture;
import ec.com.uce.application.service.FacturaServiceParalelo;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Estudiante;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.EstudianteRepositoryImpl;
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
        private EstudianteService estudianteService;

        @Override
        public int run(String... args) throws Exception {

            String hiloname = Thread.currentThread().getName();
            System.out.println("NOMBRE HILO " + hiloname);
            System.out.println("id: " + Thread.currentThread().threadId());

            System.out.println("NUEVO PROYECTO TEST");


            Estudiante e1 = new Estudiante();
            e1.setNombre("Juan");
            e1.setApellido("perez");
 
            this.estudianteService.guardar(e1);
          
            return 0;
        }
    }
}