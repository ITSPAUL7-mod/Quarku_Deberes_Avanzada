package ec.edu.uce.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
@Table(name = "productos")
public class Producto extends PanacheEntityBase {

    @Id
    @SequenceGenerator(name = "seq_producto_generador", sequenceName = "seq_producto", allocationSize = 1)
    @GeneratedValue(generator = "seq_producto_generador", strategy = GenerationType.SEQUENCE)
    @Column(name = "prod_id")
    private Long id; 

    @Column(name = "prod_nombre")
    private String nombre; 

    @Column(name = "prod_precio")
    private Double precio; 

    @Column(name = "prod_stock")
    private Integer stock; 

    @Column(name = "prod_categoria")
    private String categoria; 

    public Producto() {
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Producto [id=" + id + ", nombre=" + nombre + ", precio=" + precio + ", stock=" + stock + ", categoria="
                + categoria + "]";
    }
}