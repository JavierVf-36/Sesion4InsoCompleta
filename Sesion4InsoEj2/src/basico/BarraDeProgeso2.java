package basico;
import listeners.Listener;

public class BarraDeProgeso2 implements Listener{
    
    @Override
    public void onStart()
    {
        System.out.println("[BARRAPROGRESO] onStart:: empiezo");
    }

    @Override
    public void onProgress(int tam)
    {
        if(tam%5==0)
        {
            System.out.println("[BARRAPROGRESO] onProgress:: faltan "+tam);
        }
        
    }

    @Override
    public void onFinish(int code)
    {
        System.out.println("[BARRAPROGRESO] onFinish:: codigo "+code);
    }

}
