package main;
import listeners.Listener;
import java.util.Random;

public class ManejadorDeServicio {
    public void manejarServicio(int tam, Listener listener)
    {
        Thread hilo=new Thread(){
            public void run()
            {
                listener.onStart();
                try
                {
                    Thread.sleep(5000); //Simular la conexion a un servidor
                }catch(Exception e)
                {
                    e.printStackTrace();
                } 
                
            for(int i=tam;i>=0;i--)
            {
                try
                {
                    Thread.sleep(1000);
                }catch(Exception e)
                {
                    e.printStackTrace();
                }
                listener.onProgress(i);
            }

            Random r=new Random();
            int codError=r.nextInt(2);
            listener.onFinish(codError);
            }

           
        };

        hilo.start();
    }
}
