package entities;

// Classe privada (sem public)
abstract class FormaGeometrica {
    protected double area;
    protected double perimetro;

    public double getArea() {
        return area;
    }

    public double getPerimetro() {
        return perimetro;
    }
}
