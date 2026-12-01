package pe.unc.paiii.appareas.modelos;

public abstract class FiguraG {
    protected double ancho;
    protected double altura;
    public FiguraG(double ancho, double altura) {
        this.ancho = ancho;
        this.altura = altura;
    }
    public double getAncho() {
        return ancho;
    }
    public void setAncho(double ancho) {
        this.ancho = ancho;
    }
    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }
    public abstract double calcularArea();
}