
package dominio.Mesa;


public class ItemEstadistica {
    
    private String valor;
    private String ocurrencia;
    
    public ItemEstadistica(String valor,String ocurrencia)
    {
        this.valor = valor;
        this.ocurrencia = ocurrencia;
    }
    
    public String getValor()
    {
        return this.valor;
    }
    
    public String getOcurrencia()
    {
        return this.ocurrencia;
    }
}
