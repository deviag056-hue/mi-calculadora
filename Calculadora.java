import javax.swing.JOptionPane;

public class Calculadora {

    public static void main(String[] args) {

        double num1 = Double.parseDouble(
                JOptionPane.showInputDialog("Ingrese el primer número"));

        double num2 = Double.parseDouble(
                JOptionPane.showInputDialog("Ingrese el segundo número"));

        Suma s = new Suma();
        Resta r = new Resta();
        Multiplicacion m = new Multiplicacion();
        Division d = new Division();

        String resultado = "";

        resultado += "Suma: " + s.sumar(num1, num2) + "\n";
        resultado += "Resta: " + r.restar(num1, num2) + "\n";
        resultado += "Multiplicación: " + m.multiplicar(num1, num2) + "\n";
        resultado += "División: " + d.dividir(num1, num2);

        JOptionPane.showMessageDialog(null, resultado);
    }
}

