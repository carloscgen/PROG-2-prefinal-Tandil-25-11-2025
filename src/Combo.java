import java.util.ArrayList;
import java.util.List;

public class Combo extends Elemento {
    private List<Elemento> elementos;

    public Combo(int id, String marca) {
        super(id, marca);
        this.elementos = new ArrayList<>();
    }

    public Combo getCopiaInicial() {
        return new Combo(getId(), getMarca());
    }

    public Elemento getCopia(Promocion promocion) {
        Combo co = getCopiaInicial();

        if (promocion.cumple(this)) {
            return co;
        }

        for (Elemento elemento : elementos) {
            Elemento copiaHijo = elemento.getCopia(promocion);
            if (copiaHijo != null) {
                co.addElementos(copiaHijo);
            }
        }

        if (co.getElementos().isEmpty()) {
            return null;
        }

        return co;
    }

    public List<Elemento> getElementos() {
        return new ArrayList<>(this.elementos);
    }

    public void addElementos(Elemento e) {
        if (getMarca().equals(e.getMarca())) {
            elementos.add(e);
        }
    }

    public double getPrecio() {
        double total = 0;

        for (Elemento elemento : elementos) {
            total += elemento.getPrecio();
        }
        return total;
    }

    public List<String> getCaracteristicas() {
        List<String> caracteristicasTotales = new ArrayList<>();

        for (Elemento elemento : elementos) {
            List<String> caracteristicasElemento = elemento.getCaracteristicas();
            for (String caracteristica : caracteristicasElemento) {
                if (!caracteristicasTotales.contains(caracteristica)) {
                    caracteristicasTotales.add(caracteristica);
                }
            }
        }
        return caracteristicasTotales;
    }

}
