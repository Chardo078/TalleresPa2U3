package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.application.service.interceptors.Auditar;
import ec.com.uce.application.service.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Cliente;

import ec.com.uce.infraestructure.repository.ClienteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ClienteService {

    @Inject
    private ClienteRepositoryImpl clienteRepositoryImpl;

   
    public void guardar(Cliente cliente) {
        String hiloname = Thread.currentThread().getName();
        System.out.println("NOMBRE HILO reporte service " + hiloname);
        System.out.println("id: " + Thread.currentThread().threadId());
       
        this.clienteRepositoryImpl.persist(cliente);
    }

    @Auditar
    @MedirTiempo
    public void guardarListaClientes(List<Cliente> lista) {

        for (Cliente c : lista) {

            this.guardar(c);
        }
    }

    @Auditar
    @MedirTiempo
    public void guardarListaClientesParalelo(List<Cliente> lista) {

        lista.parallelStream().forEach(listClien->{

            this.guardar(listClien);
        
        });

    }


    public Cliente buscarCliente(Integer id) {

        return this.clienteRepositoryImpl.findById(id);
    }

    public void actualizar(Cliente cliente) {
        this.clienteRepositoryImpl.getEntityManager().merge(cliente);
    }

    public void eliminar(Integer id) {
        this.clienteRepositoryImpl.deleteById(id);
    }

}
