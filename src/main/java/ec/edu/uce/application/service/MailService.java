package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Factura;
import ec.edu.uce.domain.model.Mail;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailService {

    public void guardarMail(Mail mail){

        mail.persist();

    }

    public Mail buscarMailPorId(Integer id){

        return Mail.findById(id);
        
    }
}
