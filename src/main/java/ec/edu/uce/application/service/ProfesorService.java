package ec.edu.uce.application.service;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService {

    @Inject
    private ProfesorRepository profesorRepository;

    public void guardar(Profesor profesor) {

        this.profesorRepository.crear(profesor);

    }

    public void eliminar(Integer id) {

        this.profesorRepository.eliminar(id);
        ;

    }

    public Profesor buscarPorId(Integer id) {

        return this.profesorRepository.seleccionar(id);

    }

    public void actualizar(Profesor profesor) {

        this.profesorRepository.actualizar(profesor);

    }

    public List<Profesor> buscarProfesor() {
        return this.profesorRepository.seleccionarProfesor();
    }

    public List<Profesor> buscarProfesorPorTitulo(String titulo) {
        return this.profesorRepository.seleccionarProfesorPorTitulo(titulo);
    }

    public List<Profesor> buscarProfesorPorSalario(Double salario) {
        return this.profesorRepository.seleccionarProfesorPorSalario(salario);
    }

    public List<Profesor> consultarPorGenero(String genero){
        return profesorRepository.seleccionarPorGenero(genero);

    }

    public List<Profesor> consultarPorGeneroTyped(String genero){
        return profesorRepository.seleccionarPorGeneroTyped(genero);

    }

    public List<Profesor> consultarPorFechas(LocalDate fechaInicio, LocalDate fechaFin){
        return profesorRepository.seleccionarPorRangoFechas(fechaInicio, fechaFin);

    }

    public Long consultarContador(){
        return profesorRepository.seleccionarContar();
    }

    public List<Profesor> seleccionarPorNombreCompletoNative(String nombre){
        return profesorRepository.seleccionarPorNombreCompletoNative(nombre);
    }

    public List<Profesor> seleccionarPorCedulaNative(String cedula){
        return profesorRepository.seleccionarPorCedulaNative(cedula);
    }

    public List<Profesor> seleccionarPorSalarioNative(Double salario){
        return profesorRepository.seleccionarPorSalarioNative(salario);
    }

    public List<Profesor> seleccionarProfesoresCriteria(){
        return profesorRepository.seleccionarProfesorCriteria();

    }

    public List<Profesor> seleccionarPorNombreCriteria(String nombre){
        return profesorRepository.seleccionarPorNombreCriteria(nombre);
    }

    public List<Profesor> selecionarPorDinamico(String nombre, String cedula){
        return profesorRepository.seleccionarDinamicoCriteria(nombre, cedula);

    }


}