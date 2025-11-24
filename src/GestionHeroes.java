import java.util.ArrayList;

public class GestionHeroes {
    private ArrayList<Heroe> listaHeroes;

    public GestionHeroes() {
        this.listaHeroes = new ArrayList<>();
    }



    public boolean registrarHeroe(Heroe nuevoHeroe) {
        if (buscarHeroe(nuevoHeroe.getId()) == null) {
            listaHeroes.add(nuevoHeroe);
            return true;
        }
        return false;
    }

    // Método auxiliar para buscar por ID
    public Heroe buscarHeroe(String id) {
        for (Heroe h : listaHeroes) {
            if (h.getId().equalsIgnoreCase(id)) {
                return h;
            }
        }
        return null;
    }


    public boolean modificarHeroe(String id, String nuevoNombre, String nuevoPoder,
                                  String nuevaMision, int nuevaDificultad, double nuevoPago) {
        Heroe h = buscarHeroe(id);
        if (h != null) {
            h.setNombre(nuevoNombre);
            h.setSuperpoder(nuevoPoder);
            h.setMision(nuevaMision);
            h.setNivelDificultad(nuevaDificultad);
            h.setPagoMensual(nuevoPago);
            return true;
        }
        return false;
    }


    public ArrayList<Heroe> getListaHeroes() {
        return listaHeroes;
    }


    public boolean hayDatos() {
        return !listaHeroes.isEmpty();
    }
}