import javax.swing.JOptionPane;

/**
 * Clase principal que maneja la interacción con el usuario (UI).
 
 * Responsabilidad Única:
   - Esta clase se encarga exclusivamente del flujo de la aplicación:
     mostrar menú, pedir datos, crear la función adecuada y mostrar resultados.
   - No contiene la lógica del cálculo de cada integral (delegado a las subclases de Funcion).
 
 * Principios POO aplicados globalmente:
   - Herencia: Las subclases de Funcion tienen un comportamiento especializado que se llama en otras clases.
   - Polimorfismo: Se usa una referencia Funcion para operar sobre cualquier tipo concreto.
   - Abstracción: El método generarSalidaPasoAPaso oculta detalles internos.
   - Encapsulamiento: Cada función maneja sus propios atributos y detalles.
 */
public class IntegralCalcular {

    public static void main(String[] args) {
        int continuar; // Variable para la continuación del programa
        do {
            FuncionPresentar funcion = mostrarMenuYCrearFuncion();
            if (funcion == null) return; // Si el usuario cancela

            double li = pedirDouble("Ingrese el límite inferior:");
            double ls = pedirDouble("Ingrese el límite superior:");

            // Polimorfismo: se llama el mismo método sin saber la clase concreta.
            String salida = funcion.generarSalidaPasoAPaso(li, ls);

            JOptionPane.showMessageDialog(null, salida);

            continuar = pedirEntero("¿Desea realizar otra integral? > 1 = Si, 0 = No <", 0);
        } while (continuar == 1);
    }

    /**
      Muestra el menú y crea la instancia concreta correspondiente.
     */
    private static FuncionPresentar mostrarMenuYCrearFuncion() {
        String menu = "UPTex\n" +
                      "=======================================\n" +
                      "  Calculadora de Integrales ∫ Paso a Paso\n" +
                      "=======================================\n" +
                      "Seleccione el tipo de función:\n" +
                      "1. a·x^n ( Potencia )\n" +
                      "2. sin(x) ( Seno )\n" +
                      "3. cos(x) ( Coseno )\n" +
                      "4. e^x ( Exponencial )\n" +
                      "5. 1/x ( Recíproca )\n" +
                      "6. Ayuda\n" +
                      "Opción:";
        String opcionS = JOptionPane.showInputDialog(menu); // Muestra ventana emergente.
        if (opcionS == null) 
            return null;

        int opcion; // Se vuelve a iniciar la variable opcion ya que option pane siempre devuelve un String.

        try {
            opcion = Integer.parseInt(opcionS);
        } catch (NumberFormatException e) { // Si el texto no se puede convertir a número.
            JOptionPane.showMessageDialog(null, "Opción inválida");
            return mostrarMenuYCrearFuncion(); // volver a intentar
        }

        switch (opcion) {
            case 1:
                double a = pedirDouble("Ingrese el valor de a:");
                double n = pedirDouble("Ingrese el valor de n:");
                return new FuncionPotencia(a, n);
            case 2:
                return new FuncionSeno();
            case 3:
                return new FuncionCoseno();
            case 4:
                return new FuncionExponencial();
            case 5:
                return new FuncionReciproca();
            case 6:
                FuncionAyuda.Ayuda();
                  return mostrarMenuYCrearFuncion();
            default:
                JOptionPane.showMessageDialog(null, "Opción inválida");
                return mostrarMenuYCrearFuncion();
        }
    }

    /**
      Método para pedir un double y su validación mediante try-catch.
     */
    private static double pedirDouble(String mensaje) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(mensaje);
            if (entrada == null) System.exit(0);
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un número válido.");
            }
        }
    }

    /**
      Para pedir enteros controlando un valor por defecto en caso de error.
     */
    private static int pedirEntero(String mensaje, int defecto) {
        String entrada = JOptionPane.showInputDialog(mensaje);
        if (entrada == null) return defecto;
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return defecto;
        }
    }
}