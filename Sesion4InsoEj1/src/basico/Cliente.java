package basico;
import main.ManejadorDeServicio;
import listeners.Listener;
import basico.BarraDeProgreso;

public class Cliente {
    ManejadorDeServicio servidor;
    Listener barraDeProgreso;

    public Cliente()
    {
        servidor=new ManejadorDeServicio();
        barraDeProgreso=new BarraDeProgreso();
    }

    public void llamarServicio(int tam)
    {
        System.out.println("[CLIENTE]: llamo al servicio");
        servidor.manejarServicio(tam,barraDeProgreso);
        System.out.println("[CLIENTE]: ya estoy disponible");
    }
}
