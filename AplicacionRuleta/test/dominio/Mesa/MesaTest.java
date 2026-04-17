package dominio.Mesa;

import Exceptiones.ExceptionMesa;
import domino.Usuarios.Jugador;
import java.util.List;

public class MesaTest {

    public void ejecutar() throws ExceptionMesa {
        realizarPagoSinSorteoLanzaExcepcion();
        liquidarRondaPerdedoraActualizaSaldoBalanceYRondas();
        estadisticasSeConstruyenConResultadosAcumulados();
    }

    private void realizarPagoSinSorteoLanzaExcepcion() {
        Mesa mesa = new Mesa();
        mesa.nuevaRonda();

        boolean lanzoExcepcion = false;
        try {
            mesa.realizarPago();
        } catch (ExceptionMesa expected) {
            lanzoExcepcion = true;
        }

        Assert.isTrue(lanzoExcepcion, "Mesa debe impedir pagar antes del sorteo");
    }

    private void liquidarRondaPerdedoraActualizaSaldoBalanceYRondas() throws ExceptionMesa {
        Mesa mesa = new Mesa();
        Jugador jugador = new Jugador("1", "pw", "Jugador", 100);

        mesa.agregarJugador(jugador);
        jugador.agregarNuevaMesa(mesa);
        mesa.nuevaRonda();
        mesa.setEstrategiaAgregarApuesta(new AgregarDirectaEstrategia());
        mesa.agregarApuesta(new Directa(jugador, 10, 7));
        mesa.setEfecto(new EfectoFijo(12));

        mesa.realizarSorteo();
        mesa.realizarPago();

        Assert.equals(90, jugador.getSaldo(), "Saldo del jugador tras perder");
        Assert.equals(10, mesa.getBalance(), "Balance de mesa tras cobrar apuesta perdedora");
        Assert.equals(1, mesa.getRondas().size(), "Cantidad de rondas cerradas");
        Assert.equals(12, mesa.getRondas().get(0).getNumeroSorteado(), "Numero sorteado persistido");
    }

    private void estadisticasSeConstruyenConResultadosAcumulados() throws ExceptionMesa {
        Mesa mesa = new Mesa();
        Jugador jugador = new Jugador("1", "pw", "Jugador", 100);

        mesa.agregarJugador(jugador);
        jugador.agregarNuevaMesa(mesa);
        mesa.setApuestasHabilitadas(List.of(new Directa(), new Color(), new Docena()));

        jugarRondaPerdedora(mesa, jugador, 7, 12);
        jugarRondaPerdedora(mesa, jugador, 18, 18);

        Assert.equals(5, mesa.getEstadistica().size(), "Cantidad de estadisticas generadas");
    }

    private void jugarRondaPerdedora(Mesa mesa, Jugador jugador, int numeroApostado, int numeroSorteado) throws ExceptionMesa {
        mesa.nuevaRonda();
        mesa.setEstrategiaAgregarApuesta(new AgregarDirectaEstrategia());
        mesa.agregarApuesta(new Directa(jugador, 5, numeroApostado));
        mesa.setEfecto(new EfectoFijo(numeroSorteado));
        mesa.realizarSorteo();
        mesa.realizarPago();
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
