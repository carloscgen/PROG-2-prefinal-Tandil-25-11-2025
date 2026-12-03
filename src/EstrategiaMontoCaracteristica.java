public class EstrategiaMontoCaracteristica extends EstrategiaMonto {

    public EstrategiaMontoCaracteristica(double valor) {
        super(valor);
    }

    public double calcular(Elemento e) {
        return super.getValor() * e.getCaracteristicas().size();
    }

}