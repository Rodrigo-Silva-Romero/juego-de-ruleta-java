
package servicios;

import Exceptiones.ExceptionServices;
import fabricas.FabricaApuestas;
import dominio.Mesa.EstrategiaAgregarApuesta;

public interface ServiceLocatorApuesta {
    
    FabricaApuestas getFabricaApuestas(int cellCode)throws ExceptionServices;
    
    EstrategiaAgregarApuesta getEstrategiaAgregarApuesta(int cellCode)throws ExceptionServices;
}
