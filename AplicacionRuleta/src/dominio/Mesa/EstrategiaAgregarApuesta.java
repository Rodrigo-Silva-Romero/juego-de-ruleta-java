
package dominio.Mesa;

import Exceptiones.ExceptionMesa;


public interface EstrategiaAgregarApuesta {
    
    void agregarApuesta(Apuesta apuesta,Ronda rondaActual,Ronda rondaAnteriror)throws ExceptionMesa;
}
