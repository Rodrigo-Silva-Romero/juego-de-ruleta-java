import dominio.Mesa.MesaTest;
import dominio.Mesa.RondaTest;
import dominio.Mesa.TiposApuestaTest;

public class TestRunner {

    public static void main(String[] args) throws Exception {
        new MesaTest().ejecutar();
        new RondaTest().ejecutar();
        new TiposApuestaTest().ejecutar();
        System.out.println("Todas las pruebas pasaron correctamente.");
    }
}
