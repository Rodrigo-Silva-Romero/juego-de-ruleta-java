
package inicio;

import Sistema.Fachada;
import dominio.Mesa.Color;
import dominio.Mesa.Directa;
import dominio.Mesa.Docena;
import dominio.Mesa.EfectoCompletoEstrategia;
import dominio.Mesa.EfectoParcialEstrategia;
import dominio.Mesa.EfectoSimuladorEstrategia;
import dominio.Mesa.Mesa;
import domino.Usuarios.Crupier;
import domino.Usuarios.Jugador;

public class PrecargaDeDatos {
    
        public static void cargar() {
        Fachada logica = Fachada.getInstancia();
        
        logica.agregarCrupier(new Crupier("101","aaa","Pepe Larroza",new Mesa()));
        logica.agregarCrupier(new Crupier("102","bbb","Mauricio Silva",new Mesa()));
        logica.agregarCrupier(new Crupier("103","ccc","Carlos Fernandez",new Mesa()));
        
        logica.agregarJugador(new Jugador("201","aaa","Enrique Perez",1000));
        logica.agregarJugador(new Jugador("202","bbb","Pablo Colombo",500));
        logica.agregarJugador(new Jugador("203","ccc","Federico Castro",100));
        logica.agregarJugador(new Jugador("204","ddd","Julia Machado",50));
        logica.agregarJugador(new Jugador("205","eee","Noelia Ghidone",10));
        
        logica.agregarTipoApuesta(new Color());
        logica.agregarTipoApuesta(new Docena());
        logica.agregarTipoApuesta(new Directa());
        
        logica.agregarTipoEfecto(new EfectoCompletoEstrategia());
        logica.agregarTipoEfecto(new EfectoParcialEstrategia());
        logica.agregarTipoEfecto(new EfectoSimuladorEstrategia());
    }
}

