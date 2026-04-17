
package dominio.Mesa;


public class AgregarDirectaEstrategia implements EstrategiaAgregarApuesta {

    @Override
    public void agregarApuesta(Apuesta apuesta, Ronda rondaActual, Ronda rondaAnteriror) {
        rondaActual.setApuesta(apuesta);
    }
    
}
