package aprication;

import java.util.Locale;
import java.util.Scanner;
import entities.Calculo;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Calculo calcX = new Calculo();
        Calculo calcY = new Calculo();

        System.out.println("Insira as medidas do triângulo X:");
        calcX.definirLados(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        calcX.calcularArea();

        System.out.println("Insira as medidas do triângulo Y:");
        calcY.definirLados(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        calcY.calcularArea();

        double areaX = calcX.getArea();
        double areaY = calcY.getArea();

        System.out.printf("Área do triângulo X: %.4f%n", areaX);
        System.out.printf("Área do triângulo Y: %.4f%n", areaY);

        if (areaX > areaY) {
            System.out.println("O triângulo X possui a maior área.");
        } else if (areaY > areaX) {
            System.out.println("O triângulo Y possui a maior área.");
        } else {
            System.out.println("Ambos os triângulos têm áreas iguais.");
        }

        sc.close();
    }
}
