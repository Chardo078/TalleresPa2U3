package ec.com.uce;

import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.ClienteService;
import ec.com.uce.application.service.EstudianteService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Cliente;
import ec.com.uce.domain.model.Estudiante;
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
        private ClienteService clienteService;

        @Override
        public int run(String... args) throws Exception {

            String hiloname = Thread.currentThread().getName();
            System.out.println("NOMBRE HILO " + hiloname);
            System.out.println("id: " + Thread.currentThread().threadId());

            List<Cliente> lista = new ArrayList<>();

            for (int i = 0; i < 500000; i++) {
                Cliente  c1 = new Cliente();
                c1.setCedula((long) (173456789+i));
                c1.setCodigoContrato(123+i);
                c1.setTelefono((long) (432654644+i));
                c1.setNumCuenta((long)(654654654+i));
                
                lista.add(c1);
            }

            this.clienteService.guardarListaClientesParalelo(lista);
            return 0;
        }
    }
}
