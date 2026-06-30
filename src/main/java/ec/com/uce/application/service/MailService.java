package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.infraestructure.repository.MailRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailService {

    @Inject
    private MailRepositoryImpl mailRepository;

    @MedirTiempo
    public void guardar(Mail mail) {

        String hiloname = Thread.currentThread().getName();
        System.out.println("NOMBRE HILO mail service " + hiloname);
        System.out.println("id: " + Thread.currentThread().threadId());
        mail.persist();
        // this.mailRepository.persist(mail);
    }

    public Mail buscarPorId(Integer id) {
        return Mail.findById(id);
        // return this.mailRepository.findById(id);
    }

}