package pe.unc.paiii.appareas.modelos;

public class Cuadrado extends FiguraG {

    public Cuadrado(double ancho, double altura) {
        super(ancho, altura);
    }

    @Override
    public double calcularArea() {
        if (ancho != altura) {
            return -1;
        }
        return ancho * altura;
    }
}
