package presentacion;

import dominio.Mesa.ItemEstadistica;
import dominio.Mesa.Ronda;
import domino.Usuarios.Jugador;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import recursos.MontoTotal;

public final class MesaJugadorTableBuilder {

    public DefaultTableModel construirTablaRondas(List<Ronda> rondas, Jugador jugador) {
        DefaultTableModel datos = new DefaultTableModel();
        datos.addColumn("Ronda");
        datos.addColumn("Total apostado");
        datos.addColumn("Ganado");
        datos.addColumn("Perdido");
        datos.addColumn("Balance");
        datos.setRowCount(rondas.size());

        int fila = 0;
        for (Ronda ronda : rondas) {
            int ganado = ronda.getMontoApuestasJugador(jugador, MontoTotal.Ganado);
            int perdido = ronda.getMontoApuestasJugador(jugador, MontoTotal.Perdido);

            datos.setValueAt(String.valueOf(ronda.getNumeroDeRonda()), fila, 0);
            datos.setValueAt(String.valueOf(ronda.getMontoApuestasJugador(jugador, MontoTotal.General)), fila, 1);
            datos.setValueAt(String.valueOf(ganado), fila, 2);
            datos.setValueAt(String.valueOf(perdido), fila, 3);
            datos.setValueAt(String.valueOf(ganado - perdido), fila, 4);
            fila++;
        }

        return datos;
    }

    public DefaultTableModel construirTablaEstadisticas(List<ItemEstadistica> estadisticas) {
        DefaultTableModel datos = new DefaultTableModel();
        datos.addColumn("Valor");
        datos.addColumn("Ocurrencia");
        datos.setRowCount(estadisticas.size());

        int fila = 0;
        for (ItemEstadistica estadistica : estadisticas) {
            datos.setValueAt(estadistica.getValor(), fila, 0);
            datos.setValueAt(estadistica.getOcurrencia() + "%", fila, 1);
            fila++;
        }

        return datos;
    }
}
