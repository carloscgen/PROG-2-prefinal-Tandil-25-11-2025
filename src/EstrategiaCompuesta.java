public class EstrategiaCompuesta extends Estrategia {
    private Promocion primera;
    private Promocion segunda;

    public EstrategiaCompuesta(Promocion primera, Promocion segunda) {
        this.primera = primera;
        this.segunda = segunda;
    }

    public double calcular(Elemento e) {
        return primera.calcular(e) + segunda.calcular(e);
    }
}
