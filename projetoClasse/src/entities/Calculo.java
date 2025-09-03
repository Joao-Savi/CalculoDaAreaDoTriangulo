package entities;

public class Calculo {
    private Triangulo triangulo;

    public Calculo() {
        this.triangulo = new Triangulo();
    }

    public void definirLados(double a, double b, double c) {
        triangulo.setLados(a, b, c);
    }

    public void calcularArea() {
        double a = triangulo.getA();
        double b = triangulo.getB();
        double c = triangulo.getC();
        double p = (a + b + c) / 2.0;
        double area = Math.sqrt(p * (p - a) * (p - b) * (p - c));
        triangulo.setArea(area);
    }

    public double getArea() {
        return triangulo.getArea();
    }
}