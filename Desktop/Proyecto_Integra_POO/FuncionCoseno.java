/**
  Función f(x) = cos(x)
 */
public class FuncionCoseno extends FuncionPresentar {

    
    public String getExpresion() {
        return "cos(x)";
    }

    
    public String getAntiderivadaExpresion() {
        return "sin(x)";
    }

    
    protected double evaluarAntiderivada(double x) {
        return Math.sin(x);
    }

    protected String getReglaIntegracion() {
        return "Regla de integración ∫ cos(x) dx = sin(x) + C";
    }
}
