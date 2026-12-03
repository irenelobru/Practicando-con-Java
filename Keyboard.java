/**
 * EntradaDeTeclado
 */
import java.util.Scanner;

public class Keyboard {
    private String Keyboard;
    private int Keyboard2;
    private Scanner Scanner;
    
    public Keyboard() {
        Keyboard = "";
        Keyboard2 = 0;
        Scanner = new Scanner(System.in);
    }

    public void requestTextInput() {
        Keyboard = Scanner.nextLine();
    }

    public void requestNumberInput() {
        Keyboard2 = Scanner.nextInt();
        Scanner.nextLine();
    }

    public String getInput1() {
        return Keyboard;
    }

    public int getInput2() {
        return Keyboard2;
    }
}