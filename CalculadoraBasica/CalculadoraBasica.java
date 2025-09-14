package CalculadoraBasica;
public class CalculadoraBasica {
    private int valor1;
    private int valor2;

    public static void main(String[] args) {
        CalculadoraBasica calculadora = new CalculadoraBasica(5, 10);

        System.out.println("Calculadora basica criada");
        System.out.println("Soma: " + calculadora.somar());
        System.out.println("Subtracao: " + calculadora.subtrair());
        System.out.println("Multiplicacao: " + calculadora.multiplicar());
        System.out.println("Divisao: " + calculadora.dividir());
    }

    public CalculadoraBasica(int valor1, int valor2) {
        this.valor1 = valor1;
        this.valor2 = valor2;
    }

    public int somar() {
        return valor1 + valor2;
    }

    public int subtrair() {
        return valor1 - valor2;
    }

    public int multiplicar() {
        return valor1 * valor2;
    }

    public int dividir() {
        return valor1 / valor2;
    }
}
