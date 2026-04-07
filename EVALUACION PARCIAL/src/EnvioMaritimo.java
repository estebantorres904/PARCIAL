public class EnvioMaritimo extends Envio {
    public EnvioMaritimo(String cliente, String codigo, double pesoKg, double distanciaKm) {
        super(cliente, codigo, pesoKg, distanciaKm);
    }

    public String getMedio() {
        return "Maritimo";
    }

    public double calcularTarifa() {
        return (getDistanciaKm() * 800) + (getPesoKg() * 1000);
    }
}
