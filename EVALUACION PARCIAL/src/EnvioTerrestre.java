public class EnvioTerrestre extends Envio {
    public EnvioTerrestre(String cliente, String codigo, double pesoKg, double distanciaKm) {
        super(cliente, codigo, pesoKg, distanciaKm);
    }

    public String getMedio() {
        return "Terrestre";
    }

    public double calcularTarifa() {
        return (getDistanciaKm() * 1500) + (getPesoKg() * 2000);
    }
}
