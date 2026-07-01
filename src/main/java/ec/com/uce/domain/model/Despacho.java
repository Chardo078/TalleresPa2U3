package ec.com.uce.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
@Table(name = "despacho")

public class Despacho extends PanacheEntityBase {

    @Id
    @SequenceGenerator(name = "despacho_seq", sequenceName = "despacho_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "despacho_seq")
    public Integer id;
    public String direccion;
    public String transportista;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTransportista() {
        return transportista;
    }

    public void setTransportista(String transportista) {
        this.transportista = transportista;
    }

    @Override
    public String toString() {
        return "Despacho [id=" + id + ", direccion=" + direccion + ", transportista=" + transportista + "]";
    }

}
