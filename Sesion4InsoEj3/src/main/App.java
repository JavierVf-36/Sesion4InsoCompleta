package main;
import basico.BarraDeProgeso2;
import basico.BarraDeProgreso;
import basico.Cliente;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Cliente c=new Cliente();
        //c.llamarServicio(10); //El 10 equivale al tamaño en megas

        int opcion;
        Scanner sc=new Scanner(System.in);


        System.out.println("========================================================");
        System.out.println(" SIMULACION DE DESCARGA DE DATOS CON CONEXION A SERVIDOR");
        System.out.println("========================================================");
        do
        {
            
            System.out.println(" 1.- Barra de Progreso 1");
            System.out.println(" 2.- Barra de Progreso 2");
            System.out.println(" 3.- Salir");
            System.out.print(" Selecciona una opcion...: ");
            opcion=sc.nextInt();

            switch(opcion)
            {
                case 1:
                c.setBarraDeProgreso(new BarraDeProgreso());
                c.llamarServicio(10);
                break;

                case 2:
                c.setBarraDeProgreso(new BarraDeProgeso2());
                c.llamarServicio(10);
                break;

                case 3:
                System.out.println(" Saliendo....");
                sc.close();
                break;

                default: 
                System.out.println(" Opcion incorrecta. Selecciona una opcion valida.");
                break;
            }

        }while(opcion!=3);
    }
}
