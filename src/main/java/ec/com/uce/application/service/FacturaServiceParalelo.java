package ec.com.uce.application.service;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ec.com.uce.application.service.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaServiceParalelo {

    @Inject
    private MailServiceTarea mailServiceT;

    @Inject
    private ReporteServiceTarea reporteServicet;

    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @MedirTiempo
    public void guardar(Factura factura) throws InterruptedException, ExecutionException {

        String hiloname = Thread.currentThread().getName();
        System.out.println("NOMBRE HILO facturaservice " + hiloname);
        System.out.println("id: " + Thread.currentThread().threadId());

        this.facturaRepositoryImpl.persist(factura);

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Reporte repo = new Reporte();

        repo.setAutor("Daniel");
        repo.setDescripcion("reporte de la factura");

        // ReporteServiceTarea reporteTarea = new ReporteServiceTarea(repo,
        // reporteService);
        Future<?> reporteFut = executorService.submit(reporteServicet);

        Mail m1 = new Mail();
        m1.setAsunto("urgente");
        m1.setDestinatario("Jose Ruiz");
        m1.setContenido("contenido");

        // MailServiceTarea mailTarea = new MailServiceTarea(m1, mailService);
        Future<?> mailFut = executorService.submit(mailServiceT);

        reporteFut.get();
        mailFut.get();

        executorService.shutdown();
    }
}
