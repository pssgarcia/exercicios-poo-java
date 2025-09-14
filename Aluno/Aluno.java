package Aluno;
// Um Aluno é identificado por sua matrícula e possui um nome próprio. Ele pode fazer diversas atividades avaliativas
// ao longo do seu curso, todas elas valendo 10 pontos. Sua nota final é a média das avaliações. O aluno deve conseguir
// responder sua situação do aluno: aprovado (nota final maior ou igual a 6), em reavaliação (entre 4 e 6) ou reprovado
// (menor que 4). Se ele já fez reavaliação (atividade única, valendo 10 pontos), sua nota final é a média entre a reavaliação
// e a nota anterior do semestre. Modele esta classe em UML e implemente seu código, em conjunto com testes unitários
// para cada método de negócio.

public class Aluno {
    private int matricula;
    private String nome;
    private double[] notasAvaliacoes;
    private double notaReavaliacao;
    private boolean fezReavaliacao;

    public static final double NOTA_MINIMA = 6.0;
    public static final double NOTA_LIMITE = 4.0;
    public static void main(String args[]) {
        Aluno aluno = new Aluno(132, "Pedro", new double[]{8.0, 4.0, 6.0, 3.0});
        System.out.println("=== TESTE INICIAL ===");
        aluno.exibirNota();
        System.out.println("Situaçao: " + aluno.situacao());
        
        System.out.println("\n=== FAZENDO REAVALIAÇAO ===");
        aluno.fazerReavaliacao(3.5);
        aluno.exibirNota();
        System.out.println("Situaçao: " + aluno.situacao());
    }

    public Aluno(int matricula, String nome, double[] notasAvaliacoes) {
        this.matricula = matricula;
        this.nome = nome;
        this.notasAvaliacoes = notasAvaliacoes;
        this.fezReavaliacao = false;
        this.notaReavaliacao = 0.0;
    }

    public double getNota() {
        double notaMedia = 0;
        for(double valor : notasAvaliacoes) {
            notaMedia += valor;
        }
        notaMedia = notaMedia / notasAvaliacoes.length;
        
        if (fezReavaliacao) {
            return (notaMedia + notaReavaliacao) / 2;
        }           
        return notaMedia;
    }

    public void fazerReavaliacao(double nota) {
        if (nota < 0 || nota > 10) {
            System.out.println("Nota da reavaliação deve estar entre 0 e 10!");
            return;
        }
        if (!situacao().equals("Reavaliação")) {
            System.out.println("Aluno não está em situação de reavaliação!");
            return;
        }
        this.notaReavaliacao = nota;
        this.fezReavaliacao = true;
        System.out.println("Reavaliação realizada com nota: " + nota);
    }

    public double notaReavaliacao() {
        if (fezReavaliacao) {
            return (getNota() + notaReavaliacao) / 2;
        }
        return 0;
    }

    public void exibirNota() {
        System.out.println("Aluno: " + nome + "\nMatricula: " + matricula + "\nNota final: " + getNota());
        if (fezReavaliacao) {
            System.out.println("(Incluindo reavaliação: " + notaReavaliacao + ")");
        }
    }

    public String situacao() {
        double notaFinal = getNota();
        if (notaFinal >= NOTA_MINIMA) {
            return "Aprovado";
        } else if (notaFinal < NOTA_LIMITE) {
            return "Reprovado";
        } 
        return "Reavaliação";
    }
}
