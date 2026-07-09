package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptors.Archivo;
import ec.com.uce.application.service.interceptors.Auditar;
import ec.com.uce.application.service.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Estudiante;
import ec.com.uce.infraestructure.repository.EstudianteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteService {

    @Inject
    private EstudianteRepositoryImpl estudianteRepositoryImpl;

    @Archivo
    @Auditar
    public void guardar(Estudiante estudiante) {

        this.estudianteRepositoryImpl.persist(estudiante);

    }

    @Auditar
    public Estudiante buscarEstudiante(Integer id) {

        return this.estudianteRepositoryImpl.findById(id);
    }

    @Auditar
    public void actualizar(Estudiante estudiante) {
        this.estudianteRepositoryImpl.getEntityManager().merge(estudiante);
    }

    @Auditar
    public void eliminar(Integer id) {
        this.estudianteRepositoryImpl.deleteById(id);
    }

}
