
package controladores;

import Exceptiones.ExceptionUsuario;
import Sistema.Fachada;
import dominio.Mesa.Apuesta;
import domino.Usuarios.Crupier;
import java.util.List;
import vistas.VistaConfiguracionMesa;

public class ControladorConfiguracionMesa {
    
    private VistaConfiguracionMesa vista;
    private Fachada fachada;
    private Crupier crupier;
    
    public ControladorConfiguracionMesa(VistaConfiguracionMesa vista,Crupier crupier)
    {
        this.vista = vista;
        this.fachada = Fachada.getInstancia();
        this.crupier = crupier;
    }
    
    public void cargarListaTipoDeApuesta() 
    {
        List<Apuesta> tipos = fachada.getTiposApuesta();
        vista.cargarListaTipoDeApuesta(tipos);
    }
    
    public void operarMesa(List<Apuesta> tiposDeApuesta) {
        
        try
        {
          realizarConfiguracion(tiposDeApuesta);
          vista.abrirMesa(this.crupier.getMesa());
        }
        catch(ExceptionUsuario eu)
        {
            vista.mostrarMensajeDeError(eu.getMessage());
        }
    }
    
    public void logout()
    {
        Fachada.getInstancia().logout(this.crupier);
    }
    
    private void realizarConfiguracion(List<Apuesta> tiposDeApuesta) throws ExceptionUsuario {
        this.crupier.configurarMesa(tiposDeApuesta);
    }
    
    
}
