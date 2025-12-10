package es.upv.etsit.trabajoaplicusa;

public class Calculos { //Modulamos los calculos

    public enum Operacion { SUMAR, RESTAR, MULTIPLICAR, DIVIDIR, IGUAL, RAIZ, POTENCIA, LOGARITMO, POTENCIA_10} //Todas las posibles operaciones

    public static double operar(double a, Operacion op, double b) { //El calculo y resultado de dichas operaciones
        switch (op) {
            case SUMAR:       return a + b;
            case RESTAR:      return a - b;
            case MULTIPLICAR: return a * b;
            case DIVIDIR:     return a / b;
            case IGUAL:       return b;
            case POTENCIA:    return Math.pow(a, b);
            case RAIZ:        return Math.pow(a, 1/b); // raiz de a base b
            case LOGARITMO:   return  Math.log(a)/Math.log(b); // log(a) base b
            case POTENCIA_10: return a * Math.pow(10, b);
        }
        return 0;
    }
}
