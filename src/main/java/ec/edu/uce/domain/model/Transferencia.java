package ec.edu.uce.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "transferencia")
public class Transferencia {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,
            generator = "seq_transferencia_generador")
    @SequenceGenerator(
            name = "seq_transferencia_generador",
            sequenceName = "seq_transferencia",
            allocationSize = 1)
    @Column(name = "tran_id")
    private Integer id;

    /* 
    @ManyToMany
    @JoinTable(
            name = "transferencia_cuenta",
            joinColumns = @JoinColumn(name = "tran_id"),
            inverseJoinColumns = @JoinColumn(name = "cuen_id")
    )
    private List<Cuenta> cuentas;
*/
    @Column(name = "tran_monto")
    private BigDecimal monto;

    @Column(name = "tran_fecha")
    private LocalDateTime fecha;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Transferencia [id=" + id + ", monto=" + monto + ", fecha=" + fecha + "]";
    }

    
}