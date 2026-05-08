package uce.edu.pa2.as;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;

import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        LibroService libroService;

        @Override
        public int run(String... args) {

            Libro libro = new Libro("Java Básico","Paul Deitel",20.0);

            libroService.vender(libro);

            return 0;
        }
    }
}