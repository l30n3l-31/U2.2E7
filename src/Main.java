public class Main {
    public static void main(String[] args) {
        VehiculoElectrico auto = new VehiculoElectrico("BYD Dolphin", 45.0, 75.0);
        SurtidorElectrico surtidor = new SurtidorElectrico("EV-Fast-02", 60.0);

        surtidor.iniciarCarga(auto, 30);
    }
}