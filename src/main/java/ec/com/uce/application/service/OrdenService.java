package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Despacho;
import ec.com.uce.domain.model.Notificacion;
import ec.com.uce.domain.model.Orden;
import ec.com.uce.domain.model.Pago;
import ec.com.uce.infraestructure.repository.OrdenRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class OrdenService {

    @Inject
    OrdenRepositoryImpl ordenRepository;
    @Inject
    PagoService pagoService;
    @Inject
    DespachoService despachoService;
    @Inject
    NotificacionService notificacionService;

@MedirTiempo
    public void procesarOrdenCompleta(Orden orden) {
        System.out.println("[Hilo OrdenService] Nombre: " + Thread.currentThread().getName() + " | ID: " + Thread.currentThread().threadId());
        
        
        ordenRepository.persist(orden);

        
        Pago pago = new Pago();
        pago.metodoPago = "Tarjeta de Crédito";
        pago.estado = "Aprobado";
        pagoService.procesarPago(pago);

      
        Despacho despacho = new Despacho();
        despacho.direccion = "calle 123";
        despacho.transportista = "ServiEntreaga";
        despachoService.agendarDespacho(despacho);

       
        Notificacion notificacion = new Notificacion();
        notificacion.emailDestino = "jj@correo.com";
        notificacion.mensaje = "ordenconfirmada.";
        notificacionService.enviarNotificacion(notificacion);
    }


}
