import java.util.Scanner;

public class isStemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[8];
        double[] mediasBimestrais = new double[4];
        double semestre1, semestre2, mediaFinal;

        // Entrada de dados
        System.out.println("Digite as 8 notas anuais do aluno:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        // Médias bimestrais
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Médias semestrais
        semestre1 = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        semestre2 = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Média final
        mediaFinal = (semestre1 + semestre2) / 2;

        // Saída
        System.out.println("\n--- RESULTADOS ---");
        for (int i = 0; i < 4; i++) {
            System.out.printf("%dº Bimestre: %.1f%n", (i + 1), mediasBimestrais[i]);
        }
        System.out.printf("1º Semestre: %.1f%n", semestre1);
        System.out.printf("2º Semestre: %.1f%n", semestre2);
        System.out.printf("Média Final: %.1f%n", mediaFinal);

        sc.close();
    }
}
