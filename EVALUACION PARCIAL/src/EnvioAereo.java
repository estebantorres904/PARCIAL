public class EnvioAereo extends Envio {
    public EnvioAereo(String cliente, String codigo, double pesoKg, double distanciaKm) {
        super(cliente, codigo, pesoKg, distanciaKm);
    }

    public String getMedio() {
        return "Aereo";
    }

    public double calcularTarifa() {
        return (getDistanciaKm() * 5000) + (getPesoKg() * 4000);
    }
}
