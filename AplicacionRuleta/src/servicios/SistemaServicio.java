/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicios;

import Exceptiones.ExceptionServices;
import dominio.Mesa.EstrategiaAgregarApuesta;
import fabricas.FabricaApuestas;

/**
 *
 * @author rodri
 */
public class SistemaServicio {
    
    private ServiceLocatorApuesta servicioApuesta;
    
    public SistemaServicio()
    {
        this.servicioApuesta = new ServicioApuesta();
    }
    
     public FabricaApuestas getFabricaApuestas(int cellCode) throws ExceptionServices
     {
         return this.servicioApuesta.getFabricaApuestas(cellCode);
     }
     
     public EstrategiaAgregarApuesta getEstrategiaAgregarApuesta(int cellCode) throws ExceptionServices
     {
         return this.servicioApuesta.getEstrategiaAgregarApuesta(cellCode);
     }
}
