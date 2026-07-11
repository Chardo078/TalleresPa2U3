package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.application.service.interceptors.Auditar;
import ec.com.uce.application.service.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl reporteRepository;

    public void guardar(Reporte reporte) {

        String hiloname = Thread.currentThread().getName();
        System.out.println("NOMBRE HILO reporte service " + hiloname);
        System.out.println("id: " + Thread.currentThread().threadId());
        /*
         * try {
         * Thread.sleep(1000);
         * } catch (Exception e) {
         * 
         * }
         */

        this.reporteRepository.persist(reporte);
    }

    @Auditar
    @MedirTiempo
    public void guardarListaReportes(List<Reporte> lista) {

        for (Reporte p : lista) {

            this.guardar(p);
        }
    }

    @Auditar
    @MedirTiempo
    public void guardarListaReportesParalelo(List<Reporte> lista) {

        lista.parallelStream().forEach(rep -> {

            // aqui programo la logica que quiero que se aplique
            // a cada item de la lista

            this.guardar(rep);

        });
    }

    public Reporte buscarPorId(Integer id) {

        String hiloname = Thread.currentThread().getName();
        System.out.println("NOMBRE HILO " + hiloname);
        return this.reporteRepository.findById(id);
    }

}