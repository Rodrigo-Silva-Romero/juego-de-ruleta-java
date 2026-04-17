
package inicio;

import Iu.VentanaGeneral;

public class Inicio {

    public static void main(String[] args) {
        PrecargaDeDatos.cargar();
        VentanaGeneral ventanaGeneral = new VentanaGeneral();
        ventanaGeneral.setVisible(true);
    }
    
}
