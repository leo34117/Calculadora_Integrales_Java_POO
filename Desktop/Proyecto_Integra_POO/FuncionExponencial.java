/**
  Función f(x) = e^x
 */
public class FuncionExponencial extends FuncionPresentar {

   
    public String getExpresion() {
        return "e^x";
    }

   
    public String getAntiderivadaExpresion() {
        return "e^x";
    }

    
    protected double evaluarAntiderivada(double x) {
        return Math.exp(x);
    }

  
    protected String getReglaIntegracion() {
        return "Regla de integración ∫ e^x dx = e^x + C";
    }
}