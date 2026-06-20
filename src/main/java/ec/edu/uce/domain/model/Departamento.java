        package ec.edu.uce.domain.model;

        import java.util.List;

        import jakarta.persistence.CascadeType;
        import jakarta.persistence.Column;
        import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
        import jakarta.persistence.GenerationType;
        import jakarta.persistence.Id;
        import jakarta.persistence.ManyToMany;
        import jakarta.persistence.SequenceGenerator;
        import jakarta.persistence.Table;

        @Table(name = "departamento")
        @Entity
        public class Departamento {

            @Id
            @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_departamento_generador")
            @SequenceGenerator(name = "seq_departamento_generador", sequenceName = "seq_departamento", allocationSize = 1)
            @Column(name = "depa_id")
            private Integer id;

            @Column(name = "depa_nombre")
            private String nombre;

            @Column(name = "depa_facu")
            private String facultad;

            @ManyToMany(mappedBy = "departamentos", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
            private List<Profesor> profesores;
            
            public Integer getId() {
                return id;
            }
            public void setId(Integer id) {
                this.id = id;
            }
            public String getNombre() {
                return nombre;
            }
            public void setNombre(String nombre) {
                this.nombre = nombre;
            }
            public String getFacultad() {
                return facultad;
            }
            public void setFacultad(String facultad) {
                this.facultad = facultad;
            }
            public List<Profesor> getProfesores() {
                return profesores;
            }
            public void setProfesores(List<Profesor> profesores) {
                this.profesores = profesores;
            }
            @Override
            public String toString() {
                return "Departamento [id=" + id + ", nombre=" + nombre + ", facultad=" + facultad + "]";
            }

            


        }
