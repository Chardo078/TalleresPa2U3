package ec.com.uce.application.service.interceptors;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
public class MedirTiempoInterceptor {

    @AroundInvoke

    public Object medir(InvocationContext context) throws Exception {

        String nombreMetodo = context.getMethod().getName();
        System.out.println("inciiando metodo: " + nombreMetodo);
        long inicio = System.currentTimeMillis();

        Object resultado = context.proceed();

        long fin = System.currentTimeMillis();

        long tiempoTranscurrido = fin - inicio;

        System.out.println(
                "tienpo transcurrido :" + tiempoTranscurrido + "ms " + "   " + "Nombre del metodo: " + nombreMetodo);

        return resultado;
    }

}
