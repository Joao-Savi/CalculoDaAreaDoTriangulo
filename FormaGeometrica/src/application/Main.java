package application;

import java.util.Scanner;
import ui.UIRunner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escolha o modo de execução:");
        System.out.println("1 - Console");
        System.out.println("2 - Interface Gráfica");
        System.out.print("Opção: ");

        int opcao;
        try {
            opcao = sc.nextInt();
        } catch (java.util.InputMismatchException ime) {
            System.out.println("Opção inválida. Encerrando.");
            sc.close();
            return;
        }

        if (opcao == 1) {
            Aplicacao.executar();
        } else if (opcao == 2) {
            UIRunner.abrir(); // abre a GUI sem expor InterfaceGrafica publicamente
        } else {
            System.out.println("Opção inválida. Encerrando.");
        }

        sc.close();
    }
}
