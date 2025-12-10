package es.upv.etsit.trabajoaplicusa;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.TextView;

public class Botones { //Modulamos los botones

    private MainActivity.ESTADOS estado;
    private Calculos.Operacion OP_ANT;

    private double operando2;
    private double acumulador;
    private String operando2_str;

    private String[] memoria;
    private int indice_Mem;
    private String[] memoria_op;
    private int indice_Mem_op;
    private String operacionTexto;

    private boolean dos_veces_C;
    private boolean dos_veces_punto;
    private boolean hubo_Operacion;
    private boolean se_pulso_igual;


    private final TextView display;
    private final TextView historial;


    public Botones(TextView display, TextView historial) {
        this.display = display;
        this.historial = historial;
        aINIC();
    }

    @SuppressLint("SetTextI18n")
    private void aINIC() { //Reiniciamos la calculadora
        operando2_str = "";
        display.setText("Esperando entrada");
        historial.setText("");
        operando2 = 0.;
        acumulador = 0.;
        memoria= new String[10];// Maximo de valores guardados en Mem = 10
        memoria_op = new String[10];
        OP_ANT = Calculos.Operacion.IGUAL;
        estado = MainActivity.ESTADOS.INIC;
        dos_veces_C = false;
        indice_Mem = -1;
        indice_Mem_op = -1;
        dos_veces_punto = false;
        hubo_Operacion = false;
    }

    private String simboloDeOperacion(Calculos.Operacion op) {
        switch (op) {
            case SUMAR: return "+";
            case RESTAR: return "-";
            case MULTIPLICAR: return "×";
            case DIVIDIR: return "÷";
            case IGUAL: return "=";
            default: return "";
        }
    }

    private double miStringToDouble(String str) { //Convertimos un string a double
        return Double.parseDouble(str);
    }

    private String superindice(double numero) {
        String[] lista_supr = {
                "⁰",
                "¹",
                "²",
                "³",
                "⁴",
                "⁵",
                "⁶",
                "⁷",
                "⁸",
                "⁹"
        };

        StringBuilder resultado = new StringBuilder();
        String str = miDoubleToString(numero);

        for (char i : str.toCharArray()) {
            if (i == '-') {
                resultado.append("⁻"); // superíndice negativo
            } else if (i == '.') {
                resultado.append('.'); //punto normal (no hay superíndice)
            }
            else {
                int digito = i - '0';
                resultado.append(lista_supr[digito]);
            }
        }
        return resultado.toString();
    }
    private String subindice(double numero) {
        String[] lista_sub = {
                "₀",
                "₁",
                "₂",
                "₃",
                "₄",
                "₅",
                "₆",
                "₇",
                "₈",
                "₉"
        };

        StringBuilder resultado = new StringBuilder();
        String str = miDoubleToString(numero);

        for (char i : str.toCharArray()) {
            if (i == '-') {
                resultado.append("₋"); // signo menos subíndice
            } else if (i == '.') {
                resultado.append('.'); // punto normal (no hay subíndice)
            } else {
                int digito = i - '0';
                resultado.append(lista_sub[digito]);
            }
        }
        return resultado.toString();
    }

    @SuppressLint("DefaultLocale") //Solucion de AndroidStudio para que no salga un warning
    private String miDoubleToString(double numero) { //Convertimos un double a string
        if (numero == (long) numero) {
            return String.format("%d", (long) numero); // sin decimales
        } else {
            return String.valueOf(numero); // con decimales si es necesario
        }
    }

    @SuppressLint("SetTextI18n")
    public void alPulsarTecla(View tecla) {
        int id = tecla.getId(); // id de la tecla pulsada

        // punto pulsado
        if (id == R.id.b_punto) {
            if (!dos_veces_punto) {
                if (operando2_str.isEmpty()) {
                    operando2_str += "0" + ((TextView) tecla).getText().toString();
                } else {
                    operando2_str += ((TextView) tecla).getText().toString();
                }
                operando2 = miStringToDouble(operando2_str);
                display.setText(operando2_str);
                estado = MainActivity.ESTADOS.NUMERO;
                dos_veces_C = false;
                indice_Mem = -1;
                indice_Mem_op = -1;
                dos_veces_punto = true;
                if (se_pulso_igual) {
                    historial.setText("");
                    se_pulso_igual = false;
                }
            }
        }

        // dígito decimal pulsado
        else if (
                id == R.id.b0 ||
                        id == R.id.b1 ||
                        id == R.id.b2 ||
                        id == R.id.b3 ||
                        id == R.id.b4 ||
                        id == R.id.b5 ||
                        id == R.id.b6 ||
                        id == R.id.b7 ||
                        id == R.id.b8 ||
                        id == R.id.b9
        ) {
            operando2_str += ((TextView) tecla).getText().toString();
            operando2 = miStringToDouble(operando2_str);
            display.setText(operando2_str);
            estado = MainActivity.ESTADOS.NUMERO;
            dos_veces_C = false;
            indice_Mem = -1;
            indice_Mem_op = -1;
            if (se_pulso_igual) {
                historial.setText("");
                se_pulso_igual = false;
            }
        }

        // operación pulsada
        else if (
                id == R.id.b_mas ||
                        id == R.id.b_menos ||
                        id == R.id.b_por ||
                        id == R.id.b_div ||
                        id == R.id.b_log ||
                        id == R.id.b_elv ||
                        id == R.id.b_raiz ||
                        id == R.id.b_elv_10 ||
                        id == R.id.b_igual
        ) {
            if (estado != MainActivity.ESTADOS.OPERACION) {
                if (OP_ANT != Calculos.Operacion.IGUAL) { // si no es la primera operacion
                    //String operacionTexto; //Aqui guardamos el texto de la operacion
                    if (OP_ANT == Calculos.Operacion.RAIZ) {
                        operacionTexto =  superindice(operando2) + "√" + miDoubleToString(acumulador) + " =";
                    } else if (OP_ANT == Calculos.Operacion.LOGARITMO) {
                        operacionTexto = "log" + subindice(operando2) + "(" + miDoubleToString(acumulador) + ")" + " =";
                    } else if (OP_ANT == Calculos.Operacion.POTENCIA) {
                        operacionTexto = miDoubleToString(acumulador) + superindice(operando2) + " =";
                    } else if (OP_ANT == Calculos.Operacion.POTENCIA_10) {
                        operacionTexto = miDoubleToString(acumulador) + " *10" + superindice(operando2) + " =";
                    } else {
                        operacionTexto = miDoubleToString(acumulador) + " " + simboloDeOperacion(OP_ANT) + " " + miDoubleToString(operando2) + " =";
                    }
                    historial.setText(operacionTexto); //Pone el texto en el display del historial
                } else {
                    historial.setText(""); // Si se pulsa "=" directo sin operación, se limpia
                }
                acumulador = Calculos.operar(acumulador, OP_ANT, operando2); //Calculo en Calculos.java
                display.setText(miDoubleToString(acumulador));
            }

            // guarda operacion actual en la operacion anterior (OP_ANT)
            OP_ANT = Calculos.Operacion.IGUAL;
            if ( id == R.id.b_mas ) {
                OP_ANT = Calculos.Operacion.SUMAR;
            } else if ( id == R.id.b_menos ) {
                OP_ANT = Calculos.Operacion.RESTAR;
            } else if ( id == R.id.b_div) {
                OP_ANT = Calculos.Operacion.DIVIDIR;
            } else if (  id == R.id.b_por) {
                OP_ANT = Calculos.Operacion.MULTIPLICAR;
            } else if (  id == R.id.b_elv) {
                OP_ANT = Calculos.Operacion.POTENCIA;
            } else if (  id == R.id.b_raiz) {
                OP_ANT = Calculos.Operacion.RAIZ;
            } else if (  id == R.id.b_log) {
                OP_ANT = Calculos.Operacion.LOGARITMO;
            } else if (  id == R.id.b_elv_10) {
                OP_ANT = Calculos.Operacion.POTENCIA_10;
            }
            else { //guarda cuando se le da a IGUAL
                if (hubo_Operacion && estado != MainActivity.ESTADOS.OPERACION) {  // evita guardar el 0 inicial en memoria y guardar varias veces al pulsar multiples =
                    for (int i = memoria.length - 1; i > 0; i--) {  // desplazamiento de memoria
                        memoria[i] = memoria[i - 1];
                    }
                    memoria[0] = miDoubleToString(acumulador);  // guardar resultado en memoria
                    for (int i = memoria_op.length - 1; i > 0; i--) {  // desplazamiento de memoria
                        memoria_op[i] = memoria_op[i - 1];
                    }
                    memoria_op[0] = operacionTexto;  // guardar resultado en memoria
                }
                se_pulso_igual = true;
            }
            operando2_str = "";
            operando2 = 0.;
            estado = MainActivity.ESTADOS.OPERACION;
            dos_veces_C = false;
            indice_Mem = -1;
            indice_Mem_op = -1;
            dos_veces_punto = false;
            hubo_Operacion = true;
        }

        // porcentaje % pulsado
        else if (id == R.id.b_porc) {
            if (operando2_str.isEmpty()) {
                acumulador *= 0.01;
                String acumulador_str = miDoubleToString(acumulador);
                display.setText(acumulador_str);
                if (acumulador != Math.round(acumulador))
                    dos_veces_punto = true;
            } else {
                operando2 *= 0.01;
                operando2_str = miDoubleToString(operando2);
                display.setText(operando2_str);
                if (operando2 != Math.round(operando2))
                    dos_veces_punto = true;
            }
            dos_veces_C = false;
            indice_Mem = -1;
            indice_Mem_op = -1;
            if (se_pulso_igual) {
                historial.setText("");
                se_pulso_igual = false;
            }
        }

        // cambio signo +/- pulsado
        else if (id == R.id.b_signo) {
            if (operando2_str.isEmpty()) {
                acumulador *= -1;
                String acumulador_str = miDoubleToString(acumulador);
                display.setText(acumulador_str);
            } else {
                operando2 *= -1;
                operando2_str = miDoubleToString(operando2);
                display.setText(operando2_str);
            }
            dos_veces_C = false;
            indice_Mem = -1;
            indice_Mem_op = -1;
            if (se_pulso_igual) {
                historial.setText("");
                se_pulso_igual = false;
            }
        }

        // botón clear pulsado
        else if (id == R.id.clear) {
            if (dos_veces_C) {
                aINIC();
            } else {
                operando2_str = "";
                display.setText("0");
                operando2 = 0.;
                dos_veces_C = true;
                indice_Mem = -1;
                indice_Mem_op = -1;
                dos_veces_punto = false;
                if (se_pulso_igual) {
                    historial.setText("");
                    se_pulso_igual = false;
                }
            }
        }

        // Sacar dato de memoria
        else if(id == R.id.Mem) {

            if (memoria[0] != null) {

                if (indice_Mem+1 < memoria.length && memoria[indice_Mem+1] != null) {//memoria resultado
                    indice_Mem++;
                }
                if (indice_Mem_op + 1 < memoria_op.length && memoria_op[indice_Mem_op + 1] != null) {
                    indice_Mem_op++;
                }
                operando2_str = memoria[indice_Mem];
                operando2 = miStringToDouble(operando2_str);
                display.setText(operando2_str);
                operacionTexto = memoria_op[indice_Mem_op];
                historial.setText(operacionTexto);
                dos_veces_C = false;
                estado = MainActivity.ESTADOS.NUMERO;
            } else {
                display.setText("Memoria vacia");
                historial.setText("");
            }
        }
    }
}
