package pe.unc.paiii.appareas.modelos;

public class Triangulo extends FiguraG {

    public Triangulo(double ancho, double altura) {
        super(ancho, altura);
    }

    @Override
    public double calcularArea() {
        return (ancho * altura) / 2.0;
    }
}
