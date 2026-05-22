package mx.edu.utez.press;

public class Calculadora {

    private double numero1;
    private double numero2;

    public Calculadora (double numero1, double numero2) {
       this.numero1 = 1;
       this.numero2 = 2;
    }

    public double sumar () {
        return numero1 + numero2;
    }

    private double restar (){
        return numero1 - numero2;

    }

    private double multiplicar () {
        return numero1 * numero2;
    }

}
