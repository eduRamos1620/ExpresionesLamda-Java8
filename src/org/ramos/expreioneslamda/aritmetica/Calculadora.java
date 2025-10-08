package org.ramos.expreioneslamda.aritmetica;

public class Calculadora {
    public double computar(double a, double b, Aritmetica lambda){
        return lambda.operacion(a, b);
    }
}
