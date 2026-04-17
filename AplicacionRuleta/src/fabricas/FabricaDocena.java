
package fabricas;

import Exceptiones.ExceptionFabricaApuestas;
import dominio.Mesa.Apuesta;
import dominio.Mesa.Docena;
import domino.Usuarios.Jugador;

public class FabricaDocena implements FabricaApuestas {

    @Override
    public Apuesta crearApuesta(Jugador jugador, int monto, int cellCode) throws ExceptionFabricaApuestas {
        
        if(monto == 0)  throw new ExceptionFabricaApuestas("No se pueden realizar apuestas sin seleccionar un valor de fichas.");
        return new Docena(jugador,monto,cellCode);
    }
    
}
