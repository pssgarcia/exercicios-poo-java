package Carro;
public class Carro {

    private String placa;
    private int velocidade;
    private static final int VELOCIDADE_MAXIMA = 120;
    
    public Carro(String placa) {
        this.placa = placa;
        this.velocidade = 0;
    }
    
    public void acelerar() {
        if (velocidade < VELOCIDADE_MAXIMA) {
            velocidade += 10;
            if (velocidade > VELOCIDADE_MAXIMA) {
                velocidade = VELOCIDADE_MAXIMA;
            }
            System.out.println("Acelerando... Nova velocidade: " + velocidade + "km/h");
        } else {
            System.out.println("Velocidade máxima já atingida! (" + VELOCIDADE_MAXIMA + "km/h)");
        }
    }
    
    public void frear() {
        if (velocidade > 0) {
            velocidade -= 10;
            if (velocidade < 0) {
                velocidade = 0;
            }
            System.out.println("Freando... Nova velocidade: " + velocidade + "km/h");
        } else {
            System.out.println("Carro já está parado!");
        }
    }
    
    public void exibirVelocidadeAtual() {
        System.out.println("Carro " + placa + " - Velocidade: " + velocidade + "km/h");
    }
    
    public String getPlaca() {
        return placa;
    }
    
    public int getVelocidade() {
        return velocidade;
    }
    
    @Override
    public String toString() {
        return "Carro[placa=" + placa + ", velocidade=" + velocidade + "km/h, limite=" + VELOCIDADE_MAXIMA + "km/h]";
    }
    
    public static void main(String[] args) {
        System.out.println("=== TESTE DA CLASSE CARRO ===\n");
        
        Carro carro = new Carro("ABC-1234");
        carro.exibirVelocidadeAtual();
        
        System.out.println("\n--- Teste de Aceleração ---");
        carro.acelerar(); 
        carro.acelerar();
        carro.acelerar(); 
        carro.exibirVelocidadeAtual();
        
        System.out.println("\n--- Teste de Frenagem ---");
        carro.frear();
        carro.frear();
        carro.exibirVelocidadeAtual();
        
        System.out.println("\n--- Teste do Limite de Velocidade ---");
        Carro carroRapido = new Carro("XYZ-9999");
        carroRapido.exibirVelocidadeAtual();
        carroRapido.acelerar();
        carroRapido.acelerar(); 
        carroRapido.exibirVelocidadeAtual();
        
        System.out.println("\n--- Teste de Parada Completa ---");
        carro.frear(); 
        carro.frear();
        carro.exibirVelocidadeAtual();
        
        System.out.println("\n--- Informações dos Carros ---");
        System.out.println(carro);
        System.out.println(carroRapido);
    }
}
