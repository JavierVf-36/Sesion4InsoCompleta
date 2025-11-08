package basico;
import main.ManejadorDeServicio;
import listeners.Listener;

public class Cliente {
    ManejadorDeServicio servidor;
    Listener barraDeProgreso;

    public Cliente()
    {
        servidor=new ManejadorDeServicio();
    }

    public void llamarServicio(int tam)
    {
        System.out.println("[CLIENTE]: llamo al servicio");
        servidor.manejarServicio(tam,barraDeProgreso);
        System.out.println("[CLIENTE]: ya estoy disponible");
    }

    public void setBarraDeProgreso(Listener barraDeProgreso)
    {
        this.barraDeProgreso=barraDeProgreso;
    }

    public Listener getBarraDeProgreso()
    {
        return barraDeProgreso;
    }
}
