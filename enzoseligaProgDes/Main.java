import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Demonstração da classe Automovel
        Automovel carro = new Automovel();
        carro.setModelo("Modelo de exemplo");
        carro.setCor("Azul");
        carro.setNumeroPortas(4);
        carro.setAnoFabricacao(2025);

        System.out.println("=== Controle do automóvel ===");
        System.out.println("Modelo: " + carro.getModelo());
        carro.acelerar();
        carro.frear();

        // Programa com entrada, variáveis, operação matemática e if/else
        System.out.println("\n=== Verificação de média escolar ===");
        System.out.print("Digite o nome do aluno: ");
        String nome = scanner.nextLine();

        System.out.print("Digite a primeira nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = scanner.nextDouble();

        double mediaAluno = (nota1 + nota2) / 2;

        if (mediaAluno >= 6) {
            System.out.printf("%s foi aprovado(a), com média %.2f.%n",
                    nome, mediaAluno);
        } else {
            System.out.printf("%s foi reprovado(a), com média %.2f.%n",
                    nome, mediaAluno);
        }

        // Média, mediana e moda de pelo menos 10 números
        System.out.println("\n=== Estatísticas dos números ===");
        System.out.print("Quantos números deseja informar? ");
        int quantidade = scanner.nextInt();

        if (quantidade < 10) {
            System.out.println("É necessário informar pelo menos 10 números.");
        } else {
            double[] numeros = new double[quantidade];
            double soma = 0;

            for (int i = 0; i < quantidade; i++) {
                System.out.print("Digite o número " + (i + 1) + ": ");
                numeros[i] = scanner.nextDouble();
                soma += numeros[i];
            }

            double media = soma / quantidade;

            double[] ordenados = Arrays.copyOf(numeros, numeros.length);
            Arrays.sort(ordenados);

            double mediana;
            if (quantidade % 2 == 0) {
                mediana = (ordenados[quantidade / 2 - 1]
                        + ordenados[quantidade / 2]) / 2;
            } else {
                mediana = ordenados[quantidade / 2];
            }

            int maiorFrequencia = 0;
            double moda = ordenados[0];

            for (int i = 0; i < quantidade; i++) {
                int frequencia = 0;

                for (int j = 0; j < quantidade; j++) {
                    if (ordenados[i] == ordenados[j]) {
                        frequencia++;
                    }
                }

                if (frequencia > maiorFrequencia) {
                    maiorFrequencia = frequencia;
                    moda = ordenados[i];
                }
            }

            System.out.println("Números informados: "
                    + Arrays.toString(numeros));
            System.out.printf("Média: %.2f%n", media);
            System.out.printf("Mediana: %.2f%n", mediana);

            if (maiorFrequencia == 1) {
                System.out.println("Moda: não há; nenhum valor se repete.");
            } else {
                System.out.println("Moda: " + moda
                        + " (aparece " + maiorFrequencia + " vezes).");
            }

            if (media >= 6) {
                System.out.println("A média dos números é maior ou igual a 6.");
            } else {
                System.out.println("A média dos números é menor que 6.");
            }
        }

        scanner.close();
    }
}
