public class EstrategiaPorcentaje extends EstrategiaMonto {

    public EstrategiaPorcentaje(double valor) {
        super(valor);
    }

    public double calcular(Elemento e) {
        return e.getPrecio() * (super.getValor() / 100);
    }
}
