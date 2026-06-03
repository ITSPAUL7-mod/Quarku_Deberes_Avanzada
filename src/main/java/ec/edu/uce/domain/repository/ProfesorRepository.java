package ec.edu.uce.domain.repository;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Profesor;

public interface ProfesorRepository {

    public void crear(Profesor profesor);
    public Profesor seleccionar(Integer id);
    public void actualizar(Profesor profesor);
    public void eliminar(Integer id);
    public List<Profesor> seleccionarProfesor();
    public List<Profesor> seleccionarProfesorPorTitulo(String titulo);   
    public List<Profesor> seleccionarProfesorPorSalario(Double salario);
    public List<Profesor> seleccionarPorGenero(String genero);
    public List<Profesor> seleccionarPorGeneroTyped(String genero);
    public List<Profesor> seleccionarPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin);
    public Long seleccionarContar();
    public List<Profesor> seleccionarPorNombreCompletoNative(String nombre);
    public List<Profesor> seleccionarPorCedulaNative(String cedula);
    public List<Profesor> seleccionarPorSalarioNative(Double salario);
    public List<Profesor> seleccionarProfesorCriteria();
    public List<Profesor> seleccionarPorNombreCriteria(String nombre);
    public List<Profesor> seleccionarDinamicoCriteria(String nombre, String cedula);


}