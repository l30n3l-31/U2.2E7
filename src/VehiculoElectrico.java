public class VehiculoElectrico {
    private String modelo;
    private double capacidadBateriaKwh;
    private double nivelActual; // Porcentaje 0 a 100

    public VehiculoElectrico(String modelo, double capacidadBateriaKwh, double nivelInicial) {
        this.modelo = modelo;
        this.capacidadBateriaKwh = capacidadBateriaKwh;
        this.nivelActual = Math.max(0, Math.min(100, nivelInicial));
    }

    public String getModelo() {
        return modelo;
    }

    public double getNivelActual() {
        return nivelActual;
    }

    public void recibirCarga(double kw) {
        if (nivelActual >= 100.0) {
            return;
        }
        double incrementoPorcentaje = (kw / capacidadBateriaKwh) * 100.0;
        nivelActual = Math.min(100.0, Math.round((nivelActual + incrementoPorcentaje) * 10.0) / 10.0);
        System.out.println("  -> [" + modelo + "] Batería al " + nivelActual + "%");
    }
}