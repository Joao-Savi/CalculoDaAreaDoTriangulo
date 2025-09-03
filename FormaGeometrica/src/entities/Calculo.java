package entities;

public class Calculo {
    private Triangulo triangulo;

    public void definirLados(double a, double b, double c) {
        this.triangulo = new Triangulo(a, b, c);
        calcular();
    }

    private void calcular() {
        double a = triangulo.getA();
        double b = triangulo.getB();
        double c = triangulo.getC();

        // Perímetro
        double perimetro = a + b + c;
        triangulo.setPerimetro(perimetro);

        // Área (Heron)
        double p = perimetro / 2.0;
        double area = Math.sqrt(p * (p - a) * (p - b) * (p - c));
        triangulo.setArea(area);
    }

    public double getArea() {
        return triangulo.getArea();
    }

    public double getPerimetro() {
        return triangulo.getPerimetro();
    }
}
