
package dominio.Mesa;

import Exceptiones.ExceptionMesa;


public class AgregarDocenaEstrategia implements EstrategiaAgregarApuesta {

    @Override
    public void agregarApuesta(Apuesta apuesta, Ronda rondaActual, Ronda rondaAnteriror) throws ExceptionMesa {
        
        if(yaTieneApuestaDocena(apuesta,rondaActual)) throw new ExceptionMesa("Apuesta inválida. ya existe una apuesta en docena.");
        rondaActual.setApuesta(apuesta);
    }

    private boolean yaTieneApuestaDocena(Apuesta apuesta, Ronda rondaActual) {
        
       boolean tieneApuesta = false;
        
        for(Apuesta a : rondaActual.getTodasLasApuestas())
        {
            int code = a.getUniversalCellCode();
            
            if(code >= 40 && code <= 42 && a.getJugador().equals(apuesta.getJugador()))
            {
                return true;
            }
        }
        return tieneApuesta;
    }
    
}
