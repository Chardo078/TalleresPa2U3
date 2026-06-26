package ec.com.uce.domain.model;

import java.time.LocalDate;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "reporte")
public class Reporte extends PanacheEntityBase {

    @Id
    @SequenceGenerator(name = "repo_id_seq", sequenceName = "repo_id_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "repo_id_seq")
    @Column(name = "repo_id")
    private Integer id;

    @Column(name = "repo_titulo")
    private String titulo;

    @Column(name = "repo_descripcion")
    private String descripcion;

    @Column(name = "repo_autor")
    private String autor;

    @Column(name = "repo_fecha")
    private LocalDate fecha;

    @Column(name = "repo_estado")
    private String estado;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Reporte [id=" + id +
                ", titulo=" + titulo +
                ", descripcion=" + descripcion +
                ", autor=" + autor +
                ", fecha=" + fecha +
                ", estado=" + estado + "]";
    }
}