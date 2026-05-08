package uce.edu.pa2.as;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@ValidarLibro
@Priority(1)
public class ValidarLibroInterceptor {

    @AroundInvoke
    public Object validar(InvocationContext ctx) throws Exception {

        System.out.println("Valiando el libro antes de procesar...");

        Object[] args = ctx.getParameters();

        for (Object arg : args) {

            if (arg == null) {

                System.out.println("El libro no existe");

                return null;
            }

            if (arg instanceof Libro) {

                Libro libro = (Libro) arg;

                System.out.println(
                        "Libro encontrado: "
                                + libro.getTitulo());
            }
        }
        Object resultado = ctx.proceed();

        System.out.println("El libro ha sido validado y procesado correctamente.");

        return resultado;
    }
}