package ec.com.uce;

import ec.com.uce.application.service.EstudianteService;

import ec.com.uce.domain.model.Estudiante;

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

            Estudiante e2 = new Estudiante();
            e2.setNombre("David");
            e2.setApellido("perez");

            this.estudianteService.guardar(e2);

            Estudiante e3 = new Estudiante();
            e3.setNombre("Samuel");
            e3.setApellido("perez");

            this.estudianteService.guardar(e3);

            this.estudianteService.buscarEstudiante(1);

            e1.setApellido("Gomez");
            this.estudianteService.actualizar(e1);

            return 0;
        }
    }
}

// cada vez que se guarde un estudiante se va a llamar un interceptor
// archivoInterceptor