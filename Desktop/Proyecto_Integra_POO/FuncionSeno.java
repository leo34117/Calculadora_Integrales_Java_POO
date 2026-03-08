/**
  Función f(x) = sin(x)
 */
public class FuncionSeno extends FuncionPresentar {

    
    public String getExpresion() {
        return "sin(x)";
    }

    
    public String getAntiderivadaExpresion() {
        return "-cos(x)";
    }

    
    protected double evaluarAntiderivada(double x) {
        return -Math.cos(x);
    }

    
    protected String getReglaIntegracion() {
        return "Regla de integración ∫ sin(x) dx = -cos(x) + C";
    }
}