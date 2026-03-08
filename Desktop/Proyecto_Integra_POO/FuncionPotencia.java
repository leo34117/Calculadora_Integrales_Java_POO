/**
 * Representa funciones del tipo f(x) = a * x^n
 
 * Encapsulamiento:
   - Los atributos 'a' y 'n' son privados y sólo accesibles mediante getters si hiciera falta.
 
 * Consideración especial:
   - Caso n = -1 => integral de a * x^(-1) es a * ln|x|.
 */

/**
    La anotación @Override en Java sirve para INDICAR explícitamente al compilador que un método pretende sobrescribir (override) 
    un método heredado de una superclase o declarado en una interfaz (o de una cadena de herencia). 
    Si la firma no coincide realmente con algún método sobrescribible, el compilador emitirá un error. 
    Esto da seguridad, claridad y evita bugs sutiles.

    Resumen:
    Propósito principal: Verificación en tiempo de compilación de que estás realmente sobrescribiendo un método existente.
    Beneficio: Evita errores por escribir mal el nombre del método, por cambiar parámetros o tipo de retorno sin querer.
    Legibilidad: Deja claro a otros desarrolladores que ese método modifica (especializa) un comportamiento heredado. */

public class FuncionPotencia extends FuncionPresentar {

    private final double a;
    private final double n;

    public FuncionPotencia(double a, double n) {
        this.a = a;
        this.n = n;
    }

    
    public String getExpresion() {
        return a + "x^" + n;
    }

    
    public String getAntiderivadaExpresion() {
        if (n == -1) {
            return a + " · ln|x|";
        }
        double nuevoExp = n + 1;
        return "(" + a + " / " + nuevoExp + ") · x^" + nuevoExp;
    }

    
    protected double evaluarAntiderivada(double x) {
        if (n == -1) {
            return a * Math.log(Math.abs(x));
        }
        double nuevoExp = n + 1;
        return (a / nuevoExp) * Math.pow(x, nuevoExp);
    }

    
    protected String getReglaIntegracion() {
        if (n == -1) {
            return "Regla de integración ∫ x^(-1) dx = ln|x| + C";
        }
        return "Regla de integración ∫ x^n dx = x^(n+1)/(n+1) + C";
    }

    public double getA() {
        return a;
    }

    public double getN() {
        return n;
    }
}

