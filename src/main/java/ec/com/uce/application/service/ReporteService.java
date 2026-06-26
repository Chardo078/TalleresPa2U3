package ec.com.uce.application.service;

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
        reporte.persist();
        // this.reporteRepository.persist(reporte);
    }

    public Reporte buscarPorId(Integer id) {
        return Reporte.findById(id);
        // return this.reporteRepository.findById(id);
    }

}