package org.ramos.expreioneslamda;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class EjemploPredicate {
    public static void main(String[] args) {
        Predicate<Integer> test = num -> num > 10;
        boolean r = test.test(4);
        System.out.println("r = " + r);

        Predicate<String> test2 = rol -> rol.equals("ADMIN");
        System.out.println("test2 = " + test2.test("ADMINs"));

        BiPredicate<String, String> t3 = (a, b) -> a.equals(b);
        System.out.println("t3 = " + t3.test("admin", "no"));
    }
}
