package entities;

// Classe privada (sem public), herda de FormaGeometrica
class Triangulo extends FormaGeometrica {
    private double a, b, c;

    public Triangulo(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }

    protected void setArea(double area) {
        this.area = area;
    }

    protected void setPerimetro(double perimetro) {
        this.perimetro = perimetro;
    }
}
