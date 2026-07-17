package uce.edu.ec.application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.domain.model.Usuario;
import uce.edu.ec.infraestructure.repository.UsuarioRepositoryImpl;

@ApplicationScoped
@Transactional
public class UsuarioService {

    @Inject
    private UsuarioRepositoryImpl uri;


    public void crearUsuario(Usuario usuario){

        this.uri.persist(usuario);

    }

    public List<Usuario> buscarTodos(){
        return this.uri.findAll().list();
    }

    public void actualizarUsuario(Usuario usuario, Integer id) {

        // this.ri.getEntityManager().merge(reporte);

        Usuario base = this.buscarUsuarioId(id);
        base.setNombre(usuario.getNombre());
        base.setApellido(usuario.getApellido());
        base.setFecha_nacimiento(usuario.getFecha_nacimiento());

        // no hace falta realizar explicitamente un update

    }

    public void actualizarUsuario2(Usuario usuario) {

        Usuario base = this.buscarUsuarioId(usuario.getId());

    }

    public Usuario buscarUsuarioId(Integer id) {

        return Usuario.findById(id);
    }

    public void eliminarUsuarioId(Integer id) {

        this.uri.deleteById(id);
    }

}
