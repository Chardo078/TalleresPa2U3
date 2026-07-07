package ec.com.uce.application.service;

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

    @MedirTiempo
    public void guardar(Reporte reporte) {

        String hiloname = Thread.currentThread().getName();
        System.out.println("NOMBRE HILO reporte service " + hiloname);
        System.out.println("id: " + Thread.currentThread().threadId());

        this.reporteRepository.persist(reporte);
    }

    public Reporte buscarPorId(Integer id) {

        String hiloname = Thread.currentThread().getName();
        System.out.println("NOMBRE HILO " + hiloname);
        return this.reporteRepository.findById(id);
    }

}