import java.util.ArrayList;
import java.util.Scanner;

public class Livro {
    private String titulo;
    private String autor;
    private int numeroPaginas;
    private ArrayList<Double> avaliacoes;

    public static final double MIN_AVALIACAO = 0.0;
    public static final double MAX_AVALIACAO = 5.0;
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Livro livro = new Livro("Diario de um banana", "Robert", 200);

        livro.adicionarAvaliacao(4.5);
        livro.adicionarAvaliacao(5);
        livro.adicionarAvaliacao(3.5);
        livro.adicionarAvaliacao(2.0);

        System.out.println("=== INFORMAÇOES DO LIVRO ===");
        livro.exibirInformacoes();

        System.out.println("=== ESTIMAR TEMPO DE LEITURA ===");
        System.out.println("Quanto tempo voce gasta para ler uma pagina deste livro?");
        int minutos = sc.nextInt();
        String estimativa = livro.estimarTempoLeitura(minutos);
        System.out.println(estimativa);

        System.out.println("\n=== ADICIONAR AVALIACAO ===\n");
        System.out.println("Qual sua avaliacao?");
        double novaAvaliacao = sc.nextDouble();
        livro.adicionarAvaliacao(novaAvaliacao);

        System.out.println("\n=== INFORMAÇOES ATUALIZADAS ===");
        livro.exibirInformacoes();

        sc.close();
    }

    public Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.avaliacoes = new ArrayList<>();
    }

    public double calcularAvaliacaoMedia() {
        if (avaliacoes.isEmpty()) {
            return 0.0;
        }

        double soma = 0;
        for (double avaliacao : avaliacoes) {
            soma += avaliacao;
        }
        return soma / avaliacoes.size();
    }

    public boolean adicionarAvaliacao(double nota) {
        if (nota < MIN_AVALIACAO || nota > MAX_AVALIACAO) {
            System.out.println("Nota deve estar entre 0 e 5");
            return false;
        }
        avaliacoes.add(nota);
        System.out.println("Avaliação de " + nota + " estrelas adicionada!");
        return true;
    }

    public String estimarTempoLeitura(int minutosPorPagina) {
        if (minutosPorPagina <= 0) {
            return "Tempo por página deve ser maior que 0!";
        }

        int totalMinutos = numeroPaginas * minutosPorPagina;
        int horasLeitura = (int) (totalMinutos / 60);
        int minutosLeitura = (int) (totalMinutos % 60);
        
        return String.format("O tempo estimado de leitura de " + titulo + " é de " + horasLeitura + " hora(s) e " + minutosLeitura + " minuto(s).");
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Páginas: " + numeroPaginas);
        
        if (avaliacoes.isEmpty()) {
            System.out.println("AvaliaçAo: Sem avaliaçoes ainda");
        } else {
            System.out.printf("Avaliaçao média: %.1f/5.0 estrelas (%d avaliaçoes)%n", 
                            calcularAvaliacaoMedia(), avaliacoes.size());
        }
    }
}