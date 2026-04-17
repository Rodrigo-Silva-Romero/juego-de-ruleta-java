
package servicios;

import Exceptiones.ExceptionServices;
import dominio.Mesa.AgregarColorEstrategia;
import dominio.Mesa.AgregarDirectaEstrategia;
import dominio.Mesa.AgregarDocenaEstrategia;
import fabricas.FabricaApuestas;
import fabricas.FabricaColor;
import fabricas.FabricaDirecta;
import fabricas.FabricaDocena;
import dominio.Mesa.EstrategiaAgregarApuesta;

public class ServicioApuesta implements ServiceLocatorApuesta {
    


    @Override
    public FabricaApuestas getFabricaApuestas(int cellCode) throws ExceptionServices {
        
        if (cellCode >= 0 && cellCode <= 36) {
            return new FabricaDirecta();
        } 
        else if (cellCode >= 40 && cellCode <= 42) {
            return new FabricaDocena();
        } 
        else if (cellCode >= 43 && cellCode <= 44) {
            return new FabricaColor();
        } 
        else {
            throw new ExceptionServices("Error cellCode invalido");
        }
    }

    @Override
    public EstrategiaAgregarApuesta getEstrategiaAgregarApuesta(int cellCode) throws ExceptionServices {
        
        if (cellCode >= 0 && cellCode <= 36) {
            return new AgregarDirectaEstrategia();
        } 
        else if (cellCode >= 40 && cellCode <= 42) {
            return new AgregarDocenaEstrategia();
        } 
        else if (cellCode >= 43 && cellCode <= 44) {
            return new AgregarColorEstrategia();
        } 
        else {
            throw new ExceptionServices("Error cellCode invalido");
        }
    }

}
