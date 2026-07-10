package ec.com.uce.domain.model;


import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "cliente")
public class Cliente extends PanacheEntityBase {

    @Id
    @SequenceGenerator(name = "clie_seq_gen",sequenceName = "clie_seq",allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "clie_seq_gen")

    @Column(name = "clie_id")
    private Integer id;

    @Column(name = "clie_cedula")
    private Long cedula;

    @Column(name = "clie_numCuenta")
    private Long numCuenta;

    @Column(name = "clie_telefono")
    private Long telefono;

    @Column(name = "clie_codContrato")
    private Integer codigoContrato;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Long getCedula() {
        return cedula;
    }

    public void setCedula(Long cedula) {
        this.cedula = cedula;
    }

    public Long getNumCuenta() {
        return numCuenta;
    }

    public void setNumCuenta(Long numCuenta) {
        this.numCuenta = numCuenta;
    }

    public Long getTelefono() {
        return telefono;
    }

    public void setTelefono(Long telefono) {
        this.telefono = telefono;
    }

    public Integer getCodigoContrato() {
        return codigoContrato;
    }

    public void setCodigoContrato(Integer codigoContrato) {
        this.codigoContrato = codigoContrato;
    }

    @Override
    public String toString() {
        return "Cliente [id=" + id + ", cedula=" + cedula + ", numCuenta=" + numCuenta + ", telefono=" + telefono
                + ", codigoContrato=" + codigoContrato + "]";
    }


    
}
