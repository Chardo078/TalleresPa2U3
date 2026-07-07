package ec.com.uce.application.service;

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
public class FacturaService {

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

        this.reporteService.guardar(repo);

        Mail m1 = new Mail();
        m1.setAsunto("urgente");
        m1.setDestinatario("Jose Ruiz");
        m1.setContenido("contenido");
        this.mailService.guardar(m1);
    }

    public Factura buscarPorId(Integer id) {
        // return Factura.findById(id);
        return this.facturaRepository.findById(id);

    }

}
