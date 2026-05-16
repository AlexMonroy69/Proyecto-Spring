package co.edu.cesde.app;

import co.edu.cesde.config.CreadorSistemaVentas;

public class Main {

    public static void main(String[] args) {
        // Sistema de ventas
        SistemaVentas sistemaVentas = CreadorSistemaVentas.crear();
        sistemaVentas.run();
    }
}
