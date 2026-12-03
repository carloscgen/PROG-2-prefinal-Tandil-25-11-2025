public class EstrategiaMonto extends Estrategia {
    private double valor;

    public EstrategiaMonto(double valor) {
        this.valor = valor;
    }

    public double calcular(Elemento e) {
        return valor;
    }

    public double getValor() {
        return this.valor;
    }

    public void setValor(double val) {
        this.valor = val;
    }

}
