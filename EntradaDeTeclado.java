/**
 * EntradaDeTeclado
 */
import java.util.Scanner;

public class EntradaDeTeclado {
    private String entradaTeclado;
    private int entradaTeclado2;
    private Scanner entradaEscaner;
    
    public EntradaDeTeclado() {
        entradaTeclado = "";
        entradaTeclado2 = 0;
        entradaEscaner = new Scanner(System.in);
    }

    public void pedirEntradaTexto() {
        entradaTeclado = entradaEscaner.nextLine();
    }

    public void pedirEntradaNumero() {
        entradaTeclado2 = entradaEscaner.nextInt();
        entradaEscaner.nextLine();
    }

    public String getEntrada1() {
        return entradaTeclado;
    }

    public int getEntrada2() {
        return entradaTeclado2;
    }
}