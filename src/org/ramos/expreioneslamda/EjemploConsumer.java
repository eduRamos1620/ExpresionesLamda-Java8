package org.ramos.expreioneslamda;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.function.Consumer;

public class EjemploConsumer {
    public static void main(String[] args) {

        Consumer<Date> consumidor = fecha ->{
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            System.out.println(sdf.format(fecha));
        };

        consumidor.accept(new Date());
    }
}
