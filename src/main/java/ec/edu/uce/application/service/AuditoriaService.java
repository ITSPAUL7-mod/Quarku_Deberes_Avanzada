package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Auditoria;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaService {

    public void guardar(Auditoria auditoria){
        
        auditoria.persist();
    }

}
