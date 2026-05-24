package ec.edu.uce.domain.repository;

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
    
}
