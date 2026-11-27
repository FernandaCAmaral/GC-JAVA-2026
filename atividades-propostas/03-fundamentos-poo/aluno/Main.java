package aluno;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o nome do aluno: ");
        String nome = sc.nextLine();
        System.out.println("Digite a nota da primeira prova: ");
        double nota1 = sc.nextDouble();
        System.out.println("Digite a nota da segunda prova: ");
        double nota2 = sc.nextDouble();
        System.out.println("Digite a nota do trabalho: ");
        double nota3 = sc.nextDouble();

        Aluno aluno = new Aluno(nome, nota1, nota2, nota3);

        System.out.println("Situação do aluno " + aluno.getNome() + " com Matrícula nº " + aluno.getMatricula() + ":");
        aluno.informacoes();

        double notaFinal = aluno.precisaFinal();
        if (notaFinal == 0) {
            System.out.println("Aprovado! Não precisa realizar a prova final!");
        } else {
            System.out.printf("Precisará realizar a prova final! \nPrecisa tirar nota miníma de: %.2f\n", aluno.NOTA_MINIMA - aluno.media());
        }

        sc.close();
    }
}
