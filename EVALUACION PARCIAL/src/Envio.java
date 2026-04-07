public class Envio {
    private String cliente;
    private String codigo;
    private double pesoKg;
    private double distanciaKm;

    public Envio(String cliente, String codigo, double pesoKg, double distanciaKm) {
        this.cliente = cliente;
        this.codigo = codigo;
        this.pesoKg = pesoKg;
        this.distanciaKm = distanciaKm;
    }

    public String getCliente() {
        return cliente;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public String getMedio() {
        return "";
    }

    public double calcularTarifa() {
        return 0;
    }
}
