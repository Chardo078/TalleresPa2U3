package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Despacho;
import ec.com.uce.infraestructure.repository.DespachoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class DespachoService {

    @Inject
    DespachoRepositoryImpl despachoRepository;

    @MedirTiempo
    public void agendarDespacho(Despacho despacho) {
        System.out.println("[Hilo DespachoService] Nombre: " + Thread.currentThread().getName() + " | ID: "
                + Thread.currentThread().threadId());
        despachoRepository.persist(despacho);
    }
}
