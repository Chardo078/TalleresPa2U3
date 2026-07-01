package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Notificacion;
import ec.com.uce.infraestructure.repository.NotificacionRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class NotificacionService {

    @Inject
    NotificacionRepositoryImpl notificacionRepository;

    @MedirTiempo
    public void enviarNotificacion(Notificacion notificacion) {
        System.out.println("[Hilo NotificacionService] Nombre: " + Thread.currentThread().getName() + " | ID: " + Thread.currentThread().threadId());
        notificacionRepository.persist(notificacion);
    }
}
