package basico;
import listeners.Listener;

public class BarraDeProgreso implements Listener{

    @Override
    public void onStart()
    {
        System.out.println("[BARRAPROGRESO] onStart:: empiezo");
    }

    @Override
    public void onProgress(int tam)
    {
        System.out.println("[BARRAPROGRESO] onProgress:: faltan "+tam);
    }

    @Override
    public void onFinish(int code)
    {
        System.out.println("[BARRAPROGRESO] onFinish:: codigo "+code);
    }

}
