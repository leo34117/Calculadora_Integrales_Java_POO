import javax.swing.JOptionPane;

public class FuncionAyuda {

    public static void Ayuda() {
        String mensaje = 

            "       Calculadora de Integrales\n" +
            "=======================================\n" +
            "Esta es una calculadora de integrales que permite calcular\n" +
            "integrales definidas de diferentes funciones.\n" +
            "Funciones disponibles:\n" +
            "1. a·x^n (Potencia) Para ingresar una potencia de la forma a·x^n, ingrese los valores de a y n y los limites, todos deben ser valores numéricos.\n" +
            "2. sin(x) (Seno) Para ingresar la función seno, solo se requiere de ingresar los limites.\n" +
            "3. cos(x) (Coseno) Para ingresar la función coseno, solo se requiere de ingresar los limites.\n" +
            "4. e^x (Exponencial) Para ingresar la función exponencial, solo se requiere de ingresar los limites.\n" +
            "5. 1/x (Recíproca) Para ingresar la función recíproca, solo se requiere de ingresar los limites.\n" +
            "\n" +
            "Para usar la calculadora, seleccione una función del menú,\n" +
            "ingrese los límites de integración y la calculadora mostrará\n" +
            "el resultado paso a paso.\n";

         JOptionPane.showMessageDialog(null, mensaje, "Ayuda", JOptionPane.INFORMATION_MESSAGE);
    }
}
