package org.ramos.expreioneslamda;

import org.ramos.expreioneslamda.aritmetica.Aritmetica;
import org.ramos.expreioneslamda.aritmetica.Calculadora;

public class EjemploInterfaceFunctional {
    public static void main(String[] args) {
        Aritmetica suma = (a, b) -> a + b;
        Aritmetica resta = (a, b) -> a - b;
        Aritmetica multiplicacion = (a, b) -> a * b;
        Aritmetica division = (a, b) -> a / b;

        Calculadora calcu = new Calculadora();
        System.out.println("Suma: " + calcu.computar(5, 3, suma));
        System.out.println("Resta: " + calcu.computar(5, 3, resta));
        System.out.println("Multiplicacion: " + calcu.computar(5, 3, multiplicacion));
        System.out.println("Division: " + calcu.computar(5, 3, division));
    }
}
