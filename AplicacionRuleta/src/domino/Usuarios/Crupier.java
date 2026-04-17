
package domino.Usuarios;

import dominio.Mesa.Apuesta;
import dominio.Mesa.Mesa;
import Exceptiones.ExceptionUsuario;
import java.util.List;


public class Crupier extends Usuario {
    
    private Mesa mesaAsignada;
    
    public Crupier(String cedula, String password, String nombreCompleto,Mesa mesa) {
        super(cedula, password, nombreCompleto);
        
        this.mesaAsignada = mesa;
    }
    
    public Mesa getMesa()
    {
        return this.mesaAsignada;
    }
    
    public void configurarMesa(List<Apuesta>tiposApuesta) throws ExceptionUsuario
    {
        validarTiposApuesta(tiposApuesta);
        this.mesaAsignada.setApuestasHabilitadas(tiposApuesta);
    }

    private void validarTiposApuesta(List<Apuesta>tiposApuesta) throws ExceptionUsuario {
       if(tiposApuesta.isEmpty()) throw new ExceptionUsuario("Debe seleccionar los tipos que desea habilitar");
    }
    

}
