package org.ramos.expreioneslamda;

import org.ramos.expreioneslamda.models.Usuarios;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class EjemploConsumer {
    public static void main(String[] args) {

        Consumer<Date> consumidor = fecha ->{
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            System.out.println(sdf.format(fecha));
        };

        consumidor.accept(new Date());

        BiConsumer<String, Integer> consumidorBi = (nombre, edad) -> {
            System.out.println(nombre + " tiene " + edad + " años");
        };

        consumidorBi.accept("Toño", 27);

        //Consumer<String> consumidor2 = mensaje -> System.out.println(mensaje);
        Consumer<String> consumidor2 = System.out::println;

        consumidor2.accept("Hola que tal");

        List<String> nombres = Arrays.asList("Pepe", "Ana", "Luci", "Toño", "Juan");
        nombres.forEach(consumidor2);

        Usuarios usuarios = new Usuarios();

        BiConsumer<Usuarios, String> asignarNombre = (usuario, nombre) -> {
            usuario.setNombre(nombre);
        };

        asignarNombre.accept(usuarios, "Toño");
        System.out.println(usuarios.getNombre());

        Supplier<String> proveedor = () -> {
            return  "Hola mundo";
        };
        System.out.println(proveedor.get());
    }
}
