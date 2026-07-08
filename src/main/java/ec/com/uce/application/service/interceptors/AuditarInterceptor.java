package ec.com.uce.application.service.interceptors;

import java.time.LocalDate;
import java.util.Arrays;

import ec.com.uce.domain.model.Auditoria;
import io.quarkus.narayana.jta.QuarkusTransaction;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import jakarta.transaction.Transactional;

@Auditar
@Interceptor
public class AuditarInterceptor {

    

    @AroundInvoke
    @Transactional
    public Object auditoria(InvocationContext context) throws Exception {

       System.out.println("Auditando metodo");
        long tiempoInicio = System.currentTimeMillis();

        try {
           
            return context.proceed();

        } finally {
           

            long tiempoFin = System.currentTimeMillis();
            long tiempoTranscurrido = tiempoFin - tiempoInicio;

            
            Auditoria auditoria = new Auditoria();

            
            auditoria.setNombreMetodo(context.getMethod().getName());

            
            Object[] parametros = context.getParameters();
            String argumentosStr = parametros != null ? Arrays.toString(parametros) : "Sin argumentos";
            auditoria.setArgumentos(argumentosStr);

            auditoria.setFecha(LocalDate.now());
            auditoria.setTiempo(tiempoTranscurrido);

            
            QuarkusTransaction.requiringNew().run(() -> {
                auditoria.persist();
            });
        }

    }
}
