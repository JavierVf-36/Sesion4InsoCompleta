package main;
import basico.Cliente;

public class App {
    public static void main(String[] args) throws Exception {
        Cliente c=new Cliente();
        c.llamarServicio(10); //El 10 equivale al tamaño en megas
    }
}
