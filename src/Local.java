import java.util.ArrayList;
import java.util.List;

public class Local {
    private String nombre;
    private List<Elemento> productos;
    private Promocion promocion;

    public Local(String nombre, Promocion promocion) {
        this.nombre = nombre;
        this.productos = new ArrayList<>();
        this.promocion = promocion;
    }

    public List<Elemento> copiaProductos() {
        List<Elemento> copias = new ArrayList<>();

        for (Elemento producto : productos) {
            Elemento copia = producto.getCopia(promocion);
            if (copia != null) {
                copias.add(copia);
            }
        }

        return copias;
    }

    private boolean pertenece(Elemento e) {
        for (Elemento elemento : productos) {
            if (elemento.getId() == e.getId()) {
                return true;
            }
        }
        return false;
    }

    public double precioProductoPromocion(Elemento e) {
        double valorFinalProducto = e.getPrecio() - promocion.calcular(e);
        if (valorFinalProducto > 0) {
            return valorFinalProducto;
        }
        return 0;
    }

    public boolean estaEnPromocion(Elemento e) {
        return e.cumplePromocion(promocion) && pertenece(e);
    }

    public void setPromocion(Promocion promocion) {
        this.promocion = promocion;
    }

    public Promocion getPromocion() {
        return this.promocion;
    }

    public List<Elemento> getProductos() {
        return new ArrayList<>(this.productos);
    }

    public void agregarProductos(Elemento e) {
        this.productos.add(e);
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
