
package domino.Usuarios;

import Exceptiones.ExceptionUsuario;
import dominio.Mesa.Mesa;
import java.util.ArrayList;
import java.util.List;
import recursos.TipoUsuario;


public class SistemaUsuario {
    
    private List<Jugador> jugadores = new ArrayList();
    private List<Crupier> crupieres = new ArrayList();
    private List<Usuario> usuariosLogeados = new ArrayList();
    
    public void agregarJugador(Jugador jugador)
    {
      
        jugadores.add(jugador); 
     
    };
    
    public void agregarCrupier(Crupier crupier)
    {
      
        crupieres.add(crupier); 
     
    };
        
    
    public Usuario loginUsuario(String cedula,String password,TipoUsuario tipo) throws ExceptionUsuario
    {
        
        validarDatos(cedula,password);
        
        Usuario u = null;
        
        if(tipo.equals(TipoUsuario.Crupier)){
            
         u = login(cedula,password,this.crupieres);
        }
        else
        {
           u = login(cedula,password,this.jugadores);
        }
        
        validarUsuario(u);
        
        iniciarSesion(u);
        
        return u;
    }

        
    private Usuario login(String cedula,String password, List<? extends Usuario>usuarios) {
       
        for(Usuario u : usuarios)
        {
            if(u.validarCredenciales(cedula, password))
            {
                return u ;
            }  
        }
        
        return null;
    }
    

    private void validarDatos(String cedula, String password) throws ExceptionUsuario {
        if(cedula.isBlank() || password.isBlank())throw new ExceptionUsuario("Ingrese los campos requeridos");
    }
        
    private void validarUsuario(Usuario u) throws ExceptionUsuario {
        
        validarLogin(u);
        validarActividad(u);
    }
    
    private void validarLogin(Usuario u) throws ExceptionUsuario {
       if(u== null) throw new ExceptionUsuario("Credenciales incorrectas");
    }
        
    private void validarActividad(Usuario u) throws ExceptionUsuario {
       if(this.usuariosLogeados.contains(u))throw new ExceptionUsuario("Acceso denegado. El usuario ya tiene una sesión activa."); 
    }

    private void iniciarSesion(Usuario u) {
      this.usuariosLogeados.add(u);
    }
    
    public void logout(Usuario u)
    {
        this.usuariosLogeados.remove(u);
        //Avisar ventana (actualizar lista jugadores)
    }
    
    public Usuario getCrupierAdministradorDeMesa(Mesa mesa)
    {
        Usuario crupier = null;
        for(Crupier c: this.crupieres)
        {
           if(c.getMesa().equals(mesa)) return c; 
        }
        
        return crupier;
    }
    



}
