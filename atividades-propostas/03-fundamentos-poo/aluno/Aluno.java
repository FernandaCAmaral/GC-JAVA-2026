package aluno;

public class Aluno {
    private static int contador = 1;
    private String matricula;
    private String nome;
    private double notaProva1;
    private double notaProva2;
    private double notaTrabalho;
    final int NOTA_MINIMA = 7;

    public Aluno(String nome, double notaProva1, double notaProva2, double notaTrabalho) {
        this.matricula = String.valueOf(contador++);;
        this.nome = nome;
        this.notaProva1 = notaProva1;
        this.notaProva2 = notaProva2;
        this.notaTrabalho = notaTrabalho;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public double media() {
        double mediaPonderada;
        mediaPonderada = ((notaProva1 * 2.5) + (notaProva2 * 2.5) + (notaTrabalho * 2)) / 7;
        return mediaPonderada;
    }

    public double precisaFinal() {
        double media = media();
        if (media >= NOTA_MINIMA) {
            return 0;
        } else  {
            return NOTA_MINIMA - media;
        }
    }

    public void informacoes() {
        System.out.println("Nota da primeira prova: " + notaProva1);
        System.out.println("Nota da segunda prova: " + notaProva2);
        System.out.println("Nota do trabalho: " + notaTrabalho);
        System.out.printf("Nota atual: %.2f\n", media());
    }
}
