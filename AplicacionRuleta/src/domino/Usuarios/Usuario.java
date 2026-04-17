
package domino.Usuarios;

import java.util.Objects;

public abstract class Usuario {
    
    private static int contadorId = 0;
    protected int id;
    protected String cedula;
    protected String password;
    protected String nombreCompleto;

    public String getCedula() {
        return cedula;
    }
    
    public String getPassord() {
        return password;
    }
    
     public int getId() {
       return this.id;
    }
     
    public String getNombreCompleto() {
       return this.nombreCompleto;
    }
 
    public Usuario(String cedula,String password, String nombreCompleto)
    {
        this.cedula = cedula;
        this.password = password;
        this.nombreCompleto = nombreCompleto;
        this.contadorId ++;
        this.id = this.contadorId;
    }
    
     public Boolean validarCredenciales(String cedula,String password)
     {
       if(this.getCedula().equals(cedula) &&this.getPassord().equals(password)) return true;
       else{return false;}
     };

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Usuario usuario)) {
            return false;
        }

        return this.id == usuario.getId();
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }
  
}
