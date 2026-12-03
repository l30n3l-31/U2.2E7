public class SurtidorElectrico {
    private String idSurtidor;
    private double potenciaKw;

    public SurtidorElectrico(String idSurtidor, double potenciaKw) {
        this.idSurtidor = idSurtidor;
        this.potenciaKw = potenciaKw;
    }

    public void iniciarCarga(VehiculoElectrico vehiculo, int minutos) {
        System.out.println("[Surtidor " + idSurtidor + "] Iniciando carga en " + vehiculo.getModelo()
                + " (Nivel inicial: " + vehiculo.getNivelActual() + "%)");
        int ciclos = minutos / 10;
        for (int i = 1; i <= ciclos; i++) {
            if (vehiculo.getNivelActual() >= 100.0) {
                System.out.println("[Surtidor " + idSurtidor + "] Carga completa (100%). Deteniendo suministro.");
                break;
            }
            double energiaCiclo = potenciaKw * (10.0 / 60.0);
            System.out.println("[Surtidor " + idSurtidor + "] Enviando " + String.format("%.2f", energiaCiclo) + " kWh...");
            vehiculo.recibirCarga(energiaCiclo);
        }
        if (vehiculo.getNivelActual() >= 100.0) {
            System.out.println("[Surtidor " + idSurtidor + "] Batería al 100%. Carga finalizada.");
        }
    }
}