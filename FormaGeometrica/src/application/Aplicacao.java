package application;

import java.util.Locale;
import java.util.Scanner;
import entities.Calculo;

class Aplicacao {

    public static void executar() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Calculo calcX = new Calculo();
        Calculo calcY = new Calculo();

        System.out.println("Insira as medidas do triângulo X:");
        try {
            calcX.definirLados(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
            return; // encerra execução
        }

        System.out.println("Insira as medidas do triângulo Y:");
        calcY.definirLados(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());

        double areaX = calcX.getArea();
        double areaY = calcY.getArea();
        double perimetroX = calcX.getPerimetro();
        double perimetroY = calcY.getPerimetro();

        System.out.printf("Área do triângulo X: %.4f%n", areaX);
        System.out.printf("Perímetro do triângulo X: %.4f%n", perimetroX);

        System.out.printf("Área do triângulo Y: %.4f%n", areaY);
        System.out.printf("Perímetro do triângulo Y: %.4f%n", perimetroY);

        if (areaX > areaY) {
            System.out.println("O triângulo X possui a maior área.");
        } else if (areaY > areaX) {
            System.out.println("O triângulo Y possui a maior área.");
        } else {
            System.out.println("Ambos os triângulos têm áreas iguais.");
        }

        if (perimetroX > perimetroY) {
            System.out.println("O triângulo X possui o maior perímetro.");
        } else if (perimetroY > perimetroX) {
            System.out.println("O triângulo Y possui o maior perímetro.");
        } else {
            System.out.println("Ambos os triângulos têm perímetros iguais.");
        }

        sc.close();
    }
}
