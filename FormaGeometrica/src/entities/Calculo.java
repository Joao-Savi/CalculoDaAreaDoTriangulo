package entities;

public class Calculo {
    private Triangulo triangulo;

    public void definirLados(double a, double b, double c) {
        validarTriangulo(a, b, c);
        triangulo = new Triangulo(a, b, c);
        calcular();
    }

    private void validarTriangulo(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("Os lados devem ser maiores que zero.");
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Os lados fornecidos não formam um triângulo válido.");
        }
    }

    private void calcular() {
        double a = triangulo.getA();
        double b = triangulo.getB();
        double c = triangulo.getC();

        double perimetro = a + b + c;
        double p = perimetro / 2.0;
        double area = Math.sqrt(p * (p - a) * (p - b) * (p - c));

        triangulo.setPerimetro(perimetro);
        triangulo.setArea(area);
    }

    public double getArea() {
        return triangulo.getArea();
    }

    public double getPerimetro() {
        return triangulo.getPerimetro();
    }
}
