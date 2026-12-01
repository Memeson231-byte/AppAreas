package pe.unc.paiii.appareas.modelos;

public class Rectangulo extends FiguraG {

    public Rectangulo(double ancho, double altura) {
        super(ancho, altura);
    }

    @Override
    public double calcularArea() {
        return ancho * altura;
    }
}