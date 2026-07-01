package ec.com.uce.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
@Table(name = "notificacion")

public class Notificacion extends PanacheEntityBase {

    @Id
    @SequenceGenerator(name = "notificacion_seq", sequenceName = "notificacion_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "notificacion_seq")
    public Integer id;
    public String emailDestino;
    public String mensaje;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmailDestino() {
        return emailDestino;
    }

    public void setEmailDestino(String emailDestino) {
        this.emailDestino = emailDestino;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public String toString() {
        return "Notificacion [id=" + id + ", emailDestino=" + emailDestino + ", mensaje=" + mensaje + "]";
    }

}
