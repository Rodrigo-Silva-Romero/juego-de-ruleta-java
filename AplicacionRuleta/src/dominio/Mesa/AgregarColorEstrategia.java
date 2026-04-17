
package dominio.Mesa;

import Exceptiones.ExceptionMesa;
import java.util.List;

public class AgregarColorEstrategia implements EstrategiaAgregarApuesta {

    @Override
    public void agregarApuesta(Apuesta apuesta, Ronda rondaActual, Ronda rondaAnterior) throws ExceptionMesa {
        
        if(noExisteApuestaPerdidaMismoColor(apuesta,rondaAnterior))
        {
            rondaActual.setApuesta(apuesta);
            
        }
        else if(validarSalidaCeroRondaAnterior(rondaAnterior))
        {
            throw new ExceptionMesa("Apuesta inválida. Saldo excede la apuesta anterior a color perdida.");
        }
        else if(validarApuestaOtroColor(apuesta,rondaActual))
        {
            rondaActual.setApuesta(apuesta);
        }
        else
        {
            throw new ExceptionMesa("Apuesta inválida. Saldo excede la apuesta anterior a color perdida.");
        }

    }


    private Boolean noExisteApuestaPerdidaMismoColor(Apuesta apuesta,Ronda rondaAnterior) {
        
        boolean correcto = true;
        
        if(rondaAnterior != null)
        {
          for(Apuesta a : rondaAnterior.getApuestasPerdedoras())
          {
            if(a.getUniversalCellCode() == apuesta.getUniversalCellCode() && a.getJugador().equals(apuesta.getJugador()))
            {
                
                if(apuesta.getMonto() > a.getMonto()) return false;
            }
          }
        }

        return correcto;
    }

    private boolean validarSalidaCeroRondaAnterior( Ronda rondaAnterior) {
       return rondaAnterior.getNumeroSorteado() == 0;
    }

    private boolean validarApuestaOtroColor(Apuesta apuesta,Ronda rondaActual) {
        boolean tieneApuesta = false;
        
        List<Apuesta> apuestasColor = rondaActual.getApuestasColor();
        
        if(!apuestasColor.isEmpty())
        {
            for(Apuesta a : apuestasColor)
            {
               if(a.getUniversalCellCode() != apuesta.getUniversalCellCode() && a.getJugador().equals(apuesta.getJugador()))
                {
                 return true;
                }
             }
        }

        return tieneApuesta;
    }
}
