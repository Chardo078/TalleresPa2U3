package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.domain.model.Factura;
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

        @Override
        public int run(String... args) throws Exception {
            System.out.println("NUEVO PROYECTO TEST");

            Factura factura = new Factura();
            factura.setFecha(LocalDate.of(1998, 02, 05));
            factura.setNumero("09987565412");
            factura.setRuc("1726520495001");

            //this.facturaService.guardar(factura);

            Factura fact= this.facturaService.buscarPorId(1);
            System.out.println(fact.getNumero());


            return 0;
        }

    }
}
