
package domino.Usuarios;

import Exceptiones.ExceptionUsuario;
import dominio.Mesa.Mesa;
import java.util.ArrayList;
import java.util.List;

public class Jugador extends Usuario {
    
    private int saldo;
    private List<Mesa> mesas = new ArrayList();
    
    
    
    public Jugador(String cedula, String password, String nombreCompleto,int saldo) {
        super(cedula, password, nombreCompleto);
        this.saldo = saldo;
    }
    
    public int getSaldo()
    {
        return this.saldo;
    }
    
    public void agregarNuevaMesa(Mesa mesa)
    {
        this.mesas.add(mesa);
    }
    
    public void eliminarMesa(Mesa mesa)
    {
        this.mesas.remove(mesa);
    }
    
    public void setMontoGanado(int monto)
    {
        this.saldo += monto;
        transaccionExitosa();
    }
    
    public void descontarApuesta(int monto)
    {
        this.saldo -= monto;
        transaccionExitosa();
    }
    
    public void validarSaldoDisponible(int monto) throws ExceptionUsuario
    {
        if(monto> this.saldo)throw new ExceptionUsuario("Saldo insuficiente");
    }

    @Override
    public String getNombreCompleto() {
        return super.getNombreCompleto();
    }
    
    private void transaccionExitosa()
    {
        for(Mesa m:this.mesas)
        {
            m.transaccionFinalizada();
        }
    }
    
    
    
    
    
    
}
