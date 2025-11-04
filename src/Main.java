import funcionarios.Exercicio1;
import veiculos.Exercicio2;
import produtos.Exercicio3;
import figuras.Exercicio4;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;
    q
        do {
            System.out.println("\n========== LAB07 - Herança ==========");
            System.out.println("1. Sistema de Funcionários");
            System.out.println("2. Sistema de Veículos");
            System.out.println("3. Sistema de Produtos");
            System.out.println("4. Figuras Geométricas");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> Exercicio1.executar();
                case 2 -> Exercicio2.executar();
                case 3 -> Exercicio3.executar();
                case 4 -> Exercicio4.executar();
                case 0 -> System.out.println("Encerrando programa...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
