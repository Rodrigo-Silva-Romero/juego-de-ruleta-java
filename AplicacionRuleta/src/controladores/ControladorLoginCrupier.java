
package controladores;

import Exceptiones.ExceptionUsuario;
import Sistema.Fachada;
import domino.Usuarios.Crupier;
import recursos.TipoUsuario;
import vistas.VistaLoginCrupier;

public class ControladorLoginCrupier {
    
    private VistaLoginCrupier vista;
    private Fachada fachada;
    
    public ControladorLoginCrupier(VistaLoginCrupier vista)
    {
        this.vista = vista;
        this.fachada = Fachada.getInstancia();
    }
    
    
    public void realizarLogin(String cedula, String password) {
       
        try
        {
            Crupier crupier = (Crupier)Fachada.getInstancia().loginUsuario(cedula, password,TipoUsuario.Crupier);
            vista.iniciarMesa(crupier);
        }
        catch(ExceptionUsuario eu)
        {
           vista.mostrarMensajeDeError(eu.getMessage()); 
        }
    }
    
}
