import java.util.ArrayList;
import java.util.List;

public class GestorEnvios {
    private final List<Envio> envios = new ArrayList<>();

    public void agregarEnvio(Envio envio) {
        if (buscarPorCodigo(envio.getCodigo()) != null) {
            throw new IllegalArgumentException("Ya existe un envio con ese codigo.");
        }
        envios.add(envio);
    }

    public boolean retirarEnvio(String codigo) {
        Envio envio = buscarPorCodigo(codigo);
        if (envio == null) {
            return false;
        }
        return envios.remove(envio);
    }

    public Envio buscarPorCodigo(String codigo) {
        for (Envio envio : envios) {
            if (envio.getCodigo().equalsIgnoreCase(codigo)) {
                return envio;
            }
        }
        return null;
    }

    public List<Envio> listarEnvios() {
        return envios;
    }

    public int cantidadEnvios() {
        return envios.size();
    }

    public double calcularTotalTarifas() {
        double total = 0;
        for (Envio envio : envios) {
            total += envio.calcularTarifa();
        }
        return total;
    }
}
