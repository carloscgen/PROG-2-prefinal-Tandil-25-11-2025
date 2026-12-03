public class Promocion {
    private Condicion condicion;
    private Estrategia estrategia;

    public Promocion(Condicion condicion, Estrategia estrategia) {
        this.condicion = condicion;
        this.estrategia = estrategia;
    }

    public boolean cumple(Elemento e) {
        return condicion.cumple(e);
    }

    public double calcular(Elemento e) {
        if (cumple(e)) {
            return estrategia.calcular(e);
        }
        return 0;
    }

    public Condicion getCondicion() {
        return condicion;
    }

    public void setCondicion(Condicion condicion) {
        this.condicion = condicion;
    }

    public Estrategia getEstrategia() {
        return estrategia;
    }

    public void setEstrategia(Estrategia estrategia) {
        this.estrategia = estrategia;
    }
}
