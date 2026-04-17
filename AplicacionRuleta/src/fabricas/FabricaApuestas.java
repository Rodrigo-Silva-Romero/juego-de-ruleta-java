
package fabricas;

import Exceptiones.ExceptionFabricaApuestas;
import dominio.Mesa.Apuesta;
import domino.Usuarios.Jugador;

public interface FabricaApuestas {
    
    Apuesta crearApuesta(Jugador jugador, int monto, int cellCode)throws ExceptionFabricaApuestas;
}
