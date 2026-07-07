package ec.com.uce.application.service;

import java.util.concurrent.CompletableFuture;

import ec.com.uce.application.service.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaServiceCompletableFuture {

    @Inject
    private FacturaRepositoryImpl facturaRepository;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;

    @MedirTiempo
    public void guardar(Factura factura) {

        String hiloname = Thread.currentThread().getName();
        System.out.println("NOMBRE HILO facturaservice " + hiloname);
        System.out.println("id: " + Thread.currentThread().threadId());

        this.facturaRepository.persist(factura);

        Reporte repo = new Reporte();

        repo.setAutor("Daniel");
        repo.setDescripcion("reporte de la factura");
        CompletableFuture<Void> completableReporte = CompletableFuture
                .runAsync(() -> this.reporteService.guardar(repo));

        Mail m1 = new Mail();
        m1.setAsunto("urgente");
        m1.setDestinatario("Jose Ruiz");
        m1.setContenido("contenido");

        CompletableFuture<Void> completableMail = CompletableFuture
                .runAsync(() -> this.mailService.guardar(m1));

        CompletableFuture.allOf(completableMail, completableReporte).join();
    }

}
