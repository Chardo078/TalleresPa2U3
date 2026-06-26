package ec.com.uce.application.service;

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

    public void guardar(Mail mail) {
        mail.persist();
        // this.mailRepository.persist(mail);
    }

    public Mail buscarPorId(Integer id) {
        return Mail.findById(id);
        // return this.mailRepository.findById(id);
    }

}