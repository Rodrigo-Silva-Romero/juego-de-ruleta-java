package presentacion;

public final class CalculadorApuestaJugador {

    private static final int VALOR_FICHA_1 = 1;
    private static final int VALOR_FICHA_5 = 5;
    private static final int VALOR_FICHA_10 = 10;
    private static final int VALOR_FICHA_50 = 50;
    private static final int VALOR_FICHA_100 = 100;

    public int calcularMontoTotal(String cantFicha1, String cantFicha5, String cantFicha10, String cantFicha50, String cantFicha100) {
        int total = 0;
        total += parsearCantidad(cantFicha1) * VALOR_FICHA_1;
        total += parsearCantidad(cantFicha5) * VALOR_FICHA_5;
        total += parsearCantidad(cantFicha10) * VALOR_FICHA_10;
        total += parsearCantidad(cantFicha50) * VALOR_FICHA_50;
        total += parsearCantidad(cantFicha100) * VALOR_FICHA_100;
        return total;
    }

    private int parsearCantidad(String valorCampo) {
        if (valorCampo == null) {
            return 0;
        }

        String texto = valorCampo.trim();
        if (texto.isEmpty() || !texto.matches("\\d+")) {
            return 0;
        }

        return Integer.parseInt(texto);
    }
}
