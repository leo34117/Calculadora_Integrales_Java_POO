/**
 * Función f(x) = 1/x
 */
public class FuncionReciproca extends FuncionPresentar {

    
    public String getExpresion() {
        return "1/x";
    }

  
    public String getAntiderivadaExpresion() {
        return "ln|x|";
    }

   
    protected double evaluarAntiderivada(double x) {
        return Math.log(Math.abs(x));
    }

 
    protected String getReglaIntegracion() {
        return "Regla de integración ∫ (1/x) dx = ln|x| + C";
    }
}
