public class ProductoCaracteristicasLimitadas extends ProductoSimple {
    private final int limite;

    public ProductoCaracteristicasLimitadas(int id, String marca, double precio, int limite) {
        super(id, marca, precio);
        this.limite = limite;
    }

    protected ProductoCaracteristicasLimitadas copiaInicial() {
        return new ProductoCaracteristicasLimitadas(getId(), getMarca(), getPrecio(), limite);
    }

    public void setCaracteristicas(String ca) {
        if (getCaracteristicas().size() < this.limite) {
            setCaracteristicas(ca);
        }
    }

    public int getLimite() {
        return this.limite;
    }

}
