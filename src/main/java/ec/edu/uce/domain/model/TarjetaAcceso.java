package ec.edu.uce.domain.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "tarjeta_acceso")
public class TarjetaAcceso {

    @Id
    @SequenceGenerator(name = "seq_tarjeta_generador", sequenceName = "seq_tarjeta", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_tarjeta_generador")
    @Column(name = "tarj_id")
    private Integer id;

    @Column(name = "tarj_codigo_hex")
    private String codigoHexadecimal;

    @Column(name = "tarj_fecha_emision")
    private LocalDate fechaEmision;

    @Column(name = "tarj_activa")
    private Boolean activa;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "tarj_prof_id") 
    private Profesor profesor;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigoHexadecimal() {
        return codigoHexadecimal;
    }

    public void setCodigoHexadecimal(String codigoHexadecimal) {
        this.codigoHexadecimal = codigoHexadecimal;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Boolean getActiva() {
        return activa;
    }

    public void setActiva(Boolean activa) {
        this.activa = activa;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    @Override
    public String toString() {
        return "TarjetaAcceso [id=" + id + ", codigoHexadecimal=" + codigoHexadecimal + ", fechaEmision=" + fechaEmision
                + ", activa=" + activa + "]";
    }
}