/**
 * Abstracción:
     Esta clase representa los resultados de cada función.
     No nos interesa cómo se integra cada función, solo imprimir los resultados de
     una antiderivada simbólica y calcular el valor de la integral definida con pasos.

 * Herencia:
     Las funciones concretas (potencia, seno, coseno, etc.) extienden esta clase.
 
 * Polimorfismo:
     El método generarSalidaPasoAPaso(double li, double ls) se invoca mediante
     referencias del tipo Funcion, pero ejecuta el comportamiento concreto de cada clase.

 * Responsabilidad Única:
     Esta clase se encarga de presentar los resultados de la integración.

 * Encapsulamiento:
     No se exponen detalles internos de cómo se construyen los pasos de integración.
 */

 /**
  * Para que sirve el prefijo get.
    El prefijo get en Java es una convención de nombres para métodos que “obtienen” (devuelven) el valor de un atributo (propiedad) de un objeto. 
    A esos métodos se les llama getters o métodos de acceso (accessors).
    Ej.: getExpresion(), getA(), getN().
  */
public abstract class FuncionPresentar {

    /**
     Devuelve el nombre simbólico de la función (ej. "3.0x^2.0", "sin(x)", "e^x").
     */
    public abstract String getExpresion();

    /**
     Devuelve la expresión simbólica de la antiderivada (F(x)).
     */
    public abstract String getAntiderivadaExpresion();

    /**
     Calcula el valor de la antiderivada F(x) en un punto x.
     */
    protected abstract double evaluarAntiderivada(double x);

    /**
     Devuelve un texto que explica la regla usada (ej. "∫ x^n dx = ...").
     */
    protected abstract String getReglaIntegracion();

    /**
     * Genera la salida paso a paso de la integral definida entre li y ls.
      Aquí se concentra la lógica común para todas las funciones:
       - Mostrar encabezado
       - Mostrar regla
       - Mostrar antiderivada
       - Sustitución de límites
       - Resultado final
     
     * Polimorfismo: Cada subclase provee su propia regla y cálculo de antiderivada,
                    pero este método orquesta el formato final común.
     */
    public String generarSalidaPasoAPaso(double li, double ls) {
        StringBuilder sb = new StringBuilder();
        sb.append("\nResolviendo la integral:\n");
        sb.append("∫[").append(li).append(", ").append(ls).append("] ").append(getExpresion()).append(" dx\n");

        sb.append("\nPaso 1: ").append(getReglaIntegracion()).append("\n");
        sb.append("Antiderivada:\n");
        sb.append("F(x) = ").append(getAntiderivadaExpresion()).append("\n");

        sb.append("Paso 2: Sustitución de límites:\n");
        double valorSup = evaluarAntiderivada(ls);
        double valorInf = evaluarAntiderivada(li);
        sb.append("F(").append(ls).append(") = ").append(valorSup).append("\n");
        sb.append("F(").append(li).append(") = ").append(valorInf).append("\n");

        double resultado = valorSup - valorInf;

        sb.append("\nPaso 3: Cálculo del valor de la integral definida\n");
        sb.append("∫[").append(li).append(", ").append(ls).append("] ").append(getExpresion()).append(" dx = ").append(resultado);

        return sb.toString();
    }
}

/**
 * Resumen de cómo se cumplen los principios solicitados:

    Herencia: Todas las funciones (potencia, seno, coseno, exponencial, recíproca) extienden la clase FuncionPresentar.
    Polimorfismo: El main trabaja con referencias de tipo Funcion y llama generarSalidaPasoAPaso(...) sin saber la clase concreta.
    Responsabilidad Única:
        - Funcion y subclases: sólo definen cómo se integra cada expresión.
        - IntegralCalculator: sólo maneja la interacción con el usuario.
    Abstracción: La clase Funcion define métodos abstractos y un método común que arma la salida sin exponer cómo cada función calcula su antiderivada interna.
    Encapsulamiento: Atributos como a y n en FuncionPotencia son privados; el usuario de la clase no accede directamente a la lógica interna.
*/