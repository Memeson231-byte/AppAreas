package pe.unc.paiii.appareas.modelos;

public class Circulo extends FiguraG {

    public Circulo(double ancho, double altura) {
        super(ancho, altura);
    }
    @Override
    public double calcularArea() {
        if (ancho != altura) {
            return -1;
        }
        double radio = ancho / 2.0;
        return Math.PI * radio * radio;
    }
}
