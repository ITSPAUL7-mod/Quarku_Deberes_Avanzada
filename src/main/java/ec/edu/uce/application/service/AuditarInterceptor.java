package ec.edu.uce.application.service;

import java.time.LocalDateTime;
import java.util.List;

import ec.edu.uce.domain.model.Auditoria;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
@Priority(Interceptor.Priority.APPLICATION)
public class AuditarInterceptor {

    @Inject
    private AuditoriaService auditoriaService;

    @AroundInvoke
    public Object medirTiempoYAuditar(InvocationContext context) throws Exception {

        long inicio = System.currentTimeMillis();

        try {
            return context.proceed();
        } finally {

            long fin = System.currentTimeMillis();
            long tiempo = fin - inicio;

            String nombreMetodo = context.getMethod().getDeclaringClass().getSimpleName()
                    + "." + context.getMethod().getName();

            System.out.println("Iniciando Auditoria...");
            System.out.println("Método de la Auditoria: " + nombreMetodo);
            System.out.println("Tiempo de ejecución: " + tiempo + " ms");

            Object[] params = context.getParameters();

            if (params != null && params.length > 0) {
                for (Object param : params) {
                    
                    if (param instanceof List<?>) {
                        List<?> lista = (List<?>) param;
                        System.out.println("Detectada lista de " + lista.size() + " elementos. Desglosando auditoría...");
                        
                        for (Object elemento : lista) {
                            String argIndividual = elemento != null ? elemento.toString() : "null";
                            System.out.println("Guardando registro individual para: " + argIndividual);
                            
                            guardarRegistroAuditoria(nombreMetodo, argIndividual, tiempo);
                        }
                    } else {
                        // Comportamiento normal si el parámetro NO es una lista
                        String argNormal = param != null ? param.toString() : "null";
                        guardarRegistroAuditoria(nombreMetodo, argNormal, tiempo);
                    }
                }
            } else {
                guardarRegistroAuditoria(nombreMetodo, "Sin argumentos", tiempo);
            }

            System.out.println("Finalizando Auditoria...");
        }
    }

    private void guardarRegistroAuditoria(String nombreMetodo, String argumentos, long tiempo) {
        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setArgumentos(argumentos);
        auditoria.setFechaHoraEjecucion(LocalDateTime.now());
        auditoria.setTiempoEjecucionMs(tiempo);

        auditoriaService.guardar(auditoria);
    }
}