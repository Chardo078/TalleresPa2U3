package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Pago;
import ec.com.uce.infraestructure.repository.PagoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PagoService {


    @Inject
    PagoRepositoryImpl pagoRepository;

    @MedirTiempo
    public void procesarPago(Pago pago) {
        System.out.println("[Hilo PagoService] Nombre: " + Thread.currentThread().getName() + " | ID: " + Thread.currentThread().threadId());
        pagoRepository.persist(pago);
    }

}
