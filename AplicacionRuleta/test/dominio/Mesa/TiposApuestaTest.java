package dominio.Mesa;

import domino.Usuarios.Jugador;
import java.util.List;

public class TiposApuestaTest {

    public void ejecutar() {
        apuestaColorReconoceRojoYNegro();
        apuestaDocenaReconoceRangoCorrecto();
        estadisticasDeDirectaCalculanPorcentaje();
    }

    private void apuestaColorReconoceRojoYNegro() {
        Jugador jugador = new Jugador("1", "pw", "Jugador", 100);

        Color apuestaRojo = new Color(jugador, 10, 43);
        Color apuestaNegro = new Color(jugador, 10, 44);

        Assert.isTrue(apuestaRojo.validarApuestaGanadora(3), "Rojo debe ganar con 3");
        Assert.isTrue(!apuestaRojo.validarApuestaGanadora(6), "Rojo no debe ganar con 6");
        Assert.isTrue(apuestaNegro.validarApuestaGanadora(6), "Negro debe ganar con 6");
    }

    private void apuestaDocenaReconoceRangoCorrecto() {
        Jugador jugador = new Jugador("1", "pw", "Jugador", 100);

        Docena primeraDocena = new Docena(jugador, 10, 40);
        Docena segundaDocena = new Docena(jugador, 10, 41);
        Docena terceraDocena = new Docena(jugador, 10, 42);

        Assert.isTrue(primeraDocena.validarApuestaGanadora(12), "Primera docena debe incluir 12");
        Assert.isTrue(segundaDocena.validarApuestaGanadora(24), "Segunda docena debe incluir 24");
        Assert.isTrue(terceraDocena.validarApuestaGanadora(30), "Tercera docena debe incluir 30");
        Assert.isTrue(!terceraDocena.validarApuestaGanadora(12), "Tercera docena no debe incluir 12");
    }

    private void estadisticasDeDirectaCalculanPorcentaje() {
        Directa directa = new Directa();

        List<ItemEstadistica> estadisticas = directa.calcularEstadistica(List.of(7, 7, 18, 0));

        boolean encontroSiete = false;

        for (ItemEstadistica estadistica : estadisticas) {
            if ("7".equals(estadistica.getValor()) && "50".equals(estadistica.getOcurrencia())) {
                encontroSiete = true;
            }
        }

        Assert.isTrue(encontroSiete, "La estadistica de directa debe reflejar que el 7 ocurrio el 50%");
    }
}
