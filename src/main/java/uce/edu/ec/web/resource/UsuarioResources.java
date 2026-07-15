package uce.edu.ec.web.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import uce.edu.ec.application.service.UsuarioService;
import uce.edu.ec.domain.model.Usuario;

@Path("/usuarios")
public class UsuarioResources {

    @Inject
    private UsuarioService us;

    public  Usuario buscarPorId(Integer id){
        return this.us.buscaReporteId(id);
    }

}
