package ec.edu.uce.domain.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

//el entity es para asignar el nombre de la tabla
@Entity
// mapeamos el nombre de la tabla en la base de datos
@Table(name = "profesor")
// NamedQuery
@NamedQueries({
        @NamedQuery(name = "Profesor.buscarPorGenero", query = "SELECT e FROM Profesor e WHERE e.genero = :genero"),
        @NamedQuery(name = "Profesor.buscarPorNombreCompleto", query = "SELECT p FROM Profesor p WHERE p.nombrecompleto LIKE :nombre"),
        @NamedQuery(name = "Profesor.buscarPorRangoFechaInicioLaboral", query = "SELECT e FROM Profesor e WHERE e.fechaInicioLaboral BETWEEN :inicio AND :fin"),
        @NamedQuery(name = "Profesor.contar", query = "SELECT COUNT(e) FROM Profesor e")
})
public class Profesor {

    @Id
    @SequenceGenerator(name = "seq_profesor_generador", sequenceName = "seq_profesor", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_profesor_generador")
    @Column(name = "prof_id")
    private Integer id;

    @Column(name = "prof_cedula")
    private String cedula;

    @Column(name = "prof_nombre_completo")
    private String nombrecompleto;

    @Column(name = "prof_genero")
    private String genero;

    @Column(name = "prof_titulo")
    private String titulo;

    @Column(name = "prof_inicio_laboral")
    private LocalDate fechaInicioLaboral;

    @Column(name = "prof_salario")
    private Double salario;

    @OneToMany(mappedBy = "profesor", cascade = CascadeType.ALL)
    private List<Materia> materias;

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinTable(name = "departamento_profesor", 
    joinColumns = @JoinColumn(name = "depro_id_profesor"), 
    inverseJoinColumns = @JoinColumn(name = "departamento_depa_id"))
    private List<Departamento> departamentos;
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombrecompleto() {
        return nombrecompleto;
    }

    public void setNombrecompleto(String nombrecompleto) {
        this.nombrecompleto = nombrecompleto;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDate getFechaInicioLaboral() {
        return fechaInicioLaboral;
    }

    public void setFechaInicioLaboral(LocalDate fechaInicioLaboral) {
        this.fechaInicioLaboral = fechaInicioLaboral;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "Profesor [id=" + id + ", cedula=" + cedula + ", nombrecompleto=" + nombrecompleto + ", genero=" + genero
                + ", titulo=" + titulo + ", fechaInicioLaboral=" + fechaInicioLaboral + ", salario=" + salario + "]";
    }

    public List<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(List<Materia> materias) {
        this.materias = materias;
    }

    public List<Departamento> getDepartamentos() {
        return departamentos;
    }

    public void setDepartamentos(List<Departamento> departamentos) {
        this.departamentos = departamentos;
    }

}