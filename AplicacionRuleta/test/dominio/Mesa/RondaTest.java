package dominio.Mesa;

import domino.Usuarios.Jugador;
import java.util.List;
import recursos.MontoTotal;

public class RondaTest {

    public void ejecutar() {
        liquidarApuestasSeparaGanadorasYPerdedoras();
    }

    private void liquidarApuestasSeparaGanadorasYPerdedoras() {
        Jugador jugador = new Jugador("1", "pw", "Jugador", 100);
        Ronda ronda = new Ronda();

        ronda.setApuesta(new Directa(jugador, 10, 7));
        ronda.setApuesta(new Directa(jugador, 5, 3));
        ronda.setEfecto(new EfectoFijo(7));

        Assert.equals(7, ronda.sortear(List.of()), "Numero sorteado por efecto fijo");

        ronda.analizarResultados();
        int resultadoLiquidacion = ronda.liquidarApuestas();

        Assert.equals(5, ronda.getRecoleccion(), "Monto recolectado");
        Assert.equals(370, ronda.getLiquidacion(), "Monto liquidado a ganadores");
        Assert.equals(-365, resultadoLiquidacion, "Resultado neto de la ronda");
        Assert.equals(370, ronda.getMontoApuestasJugador(jugador, MontoTotal.Ganado), "Monto ganado por el jugador");
        Assert.equals(5, ronda.getMontoApuestasJugador(jugador, MontoTotal.Perdido), "Monto perdido por el jugador");
    }

    private static final class EfectoFijo implements EstrategiaTipoEfecto {

        private final int numeroSorteado;

        private EfectoFijo(int numeroSorteado) {
            this.numeroSorteado = numeroSorteado;
        }

        @Override
        public Integer realizarEfecto(List<Integer> numerosSorteados, List<Integer> numerosApuestaDirecta) {
            return numeroSorteado;
        }
    }
}
