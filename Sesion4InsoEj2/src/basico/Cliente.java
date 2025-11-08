package basico;
import main.ManejadorDeServicio;
import listeners.Listener;
import basico.BarraDeProgreso;
import basico.BarraDeProgeso2;

public class Cliente {
    ManejadorDeServicio servidor;
    Listener barraDeProgreso;

    public Cliente()
    {
        servidor=new ManejadorDeServicio();
        barraDeProgreso=new BarraDeProgeso2();
    }

    public void llamarServicio(int tam)
    {
        System.out.println("[CLIENTE]: llamo al servicio");
        servidor.manejarServicio(tam,barraDeProgreso);
        System.out.println("[CLIENTE]: ya estoy disponible");
    }
}
