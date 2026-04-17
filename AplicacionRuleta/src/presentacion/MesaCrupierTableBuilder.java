package presentacion;

import dominio.Mesa.Ronda;
import domino.Usuarios.Jugador;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public final class MesaCrupierTableBuilder {

    public DefaultTableModel construirTablaJugadores(List<Jugador> jugadores) {
        DefaultTableModel datos = new DefaultTableModel();
        datos.addColumn("Jugador");
        datos.addColumn("Saldo");
        datos.setRowCount(jugadores.size());

        int fila = 0;
        for (Jugador jugador : jugadores) {
            datos.setValueAt(jugador.getNombreCompleto(), fila, 0);
            datos.setValueAt(jugador.getSaldo(), fila, 1);
            fila++;
        }

        return datos;
    }

    public DefaultTableModel construirTablaRondas(List<Integer> historialBalance, List<Ronda> rondas) {
        DefaultTableModel datos = new DefaultTableModel();
        datos.addColumn("Ronda");
        datos.addColumn("Balance anterior");
        datos.addColumn("Apuestas");
        datos.addColumn("Recolección");
        datos.addColumn("Liquidación");
        datos.addColumn("Balance posterior");
        datos.setRowCount(rondas.size());

        for (int i = 0; i < rondas.size(); i++) {
            Ronda ronda = rondas.get(i);
            int balanceAnterior = historialBalance.get(i);
            int balancePosterior = balanceAnterior + (ronda.getRecoleccion() - ronda.getLiquidacion());

            datos.setValueAt(String.valueOf(ronda.getNumeroDeRonda()), i, 0);
            datos.setValueAt(String.valueOf(balanceAnterior), i, 1);
            datos.setValueAt(String.valueOf(ronda.getMontoTotalApuestas()), i, 2);
            datos.setValueAt(String.valueOf(ronda.getRecoleccion()), i, 3);
            datos.setValueAt(String.valueOf(ronda.getLiquidacion()), i, 4);
            datos.setValueAt(String.valueOf(balancePosterior), i, 5);
        }

        return datos;
    }

    public String construirUltimosLanzamientos(List<Ronda> rondas) {
        StringBuilder builder = new StringBuilder("Últimos lanzamientos:");

        for (Ronda ronda : rondas) {
            builder.append(" ").append(ronda.getNumeroSorteado());
        }

        return builder.toString();
    }
}
