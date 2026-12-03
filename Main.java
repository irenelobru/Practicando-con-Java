public class Main {
    public static void main (String[]args){
        EntradaDeTeclado keyboard = new EntradaDeTeclado();

        String name = "";
        int option = 0;
        boolean running = true;
        
        System.out.println("Bienvenid@ a este programa. Antes de empezar, ¿cómo te llamas?");
        keyboard.pedirEntradaTexto();
        name = keyboard.getEntrada1();
        
        System.out.println("Encantado de conocerte, " + name + ".");
        System.out.println();
        System.out.println("Te presento el menú de opciones, donde puedes elegir a qué juego vas a jugar.");
        System.out.println();
        
        while (running) {
        System.out.println("M E N Ú:");
        System.out.println("1. Compara dos números");
        System.out.println("2. Par o impar");
        System.out.println("3. Haz una operación con dos números");
        System.out.println("4. Altura y ancho de un cuadrado");
        System.out.println("5. Altura de un triángulo");
        System.out.println("6. Salir");
        System.out.println();
        
        System.out.println("Elige una opción:");
        keyboard.pedirEntradaNumero();
        option = keyboard.getEntrada2();
        
        switch (option){
            
            case 1:
                CompareNumbers();
                System.out.println();
                break;
                
            case 2:
                EvenOdd();
                System.out.println();
                break;
            
            case 3:
                Operation();
                System.out.println();
                break;
            
            case 4:
                Square();
                System.out.println();
                break;
                    
            case 5:
                 Triangle();
                 System.out.println();
                 break;
                 
            case 6:
                System.out.println("Gracias por jugar. ¡Nos vemos pronto!");
                running = false;
                break;
            
            default:
                System.out.println("Respuesta inválida. Inténtalo de nuevo.");
                System.out.println();
                break;
        }
    
    }
        }

        // FUNCIONES 

        /**
             * Compara dos números enteros y determinar si a es mayor, menor o igual que b.
             * 
             * @param a es el primer número entero escrito por teclado.
             * @param b es el segundo número entero escrito por teclado.
             * 
             */

        public static void CompareNumbers(){
            EntradaDeTeclado keyboard = new EntradaDeTeclado();

            int a = 0;
            int b = 0;
        
            System.out.println("Escribe un número entero.");
            keyboard.pedirEntradaNumero();
            a = keyboard.getEntrada2();
        
            System.out.println("Escribe un segundo número entero.");
            keyboard.pedirEntradaNumero();
            b = keyboard.getEntrada2();
        
            if (a > b){
                System.out.println(a + " es mayor que " + b + ".");

            }else if (a < b){
                System.out.println(a + " es menor que " + b +".");

            }else {
                System.out.println("Los números son iguales.");
            }
        }
        
        /**
         * Indica si un número es par o impar.
         * 
         * @param a es el número entero pedido por teclado.
         * 
         */

        public static void EvenOdd(){
            EntradaDeTeclado keyboard = new EntradaDeTeclado();

            int num = 0; 
                
            System.out.println("Escribe un número entero.");
            keyboard.pedirEntradaNumero();
            num = keyboard.getEntrada2();
        
            if (num % 2 == 0){
            
                System.out.println(num + " es par.");
            }else {
                System.out.println(num + " es impar.");}
        }
       
        /**
         * Se piden dos números por teclado y un signo de operación matemática para hacer el cálculo.
         * 
         * @param a es el primer número pedido.
         * @param b es el segundo número pedido.
         * 
         */

        public static void Operation(){
            EntradaDeTeclado keyboard = new EntradaDeTeclado();

            int a = 0;
            int b = 0;
        
            String op = ""; 
        
            double result = 0;
        
            System.out.println("Escribe un número entero.");
            keyboard.pedirEntradaNumero();
            a = keyboard.getEntrada2();
        
            System.out.println("Escribe un segundo número entero.");
            keyboard.pedirEntradaNumero();
            b = keyboard.getEntrada2();
        
            System.out.println("Escribe + para sumar, - para restar, * para multiplicar y / para dividir.");
            keyboard.pedirEntradaTexto();
            op = keyboard.getEntrada1();
                
                switch (op){
                
                    case "+": 
                        result = a + b;
                        break;
                
                    case "-":
                        result = a - b;
                        break;
                
                    case "*":
                        result = a * b;
                        break;
                
                    case "/":
                        if (b != 0){
                            result = (double) a / b;
                        }else {
                            System.out.println("No puedes dividir entre 0.");
                            return;
                        }break;
                    
                    default:
                        System.out.println("Operación inválida. Inténtalo de nuevo.");
                        return;
            }
            System.out.println("El resultado es " + result + ".");
        }
        
        /**
         * Se piden dos números, la altura y el ancho, para hacer un cuadrado.
         * 
         * @param a es la altura.
         * @param b es el ancho.
         * 
         */

        public static void Square(){
            EntradaDeTeclado keyboard = new EntradaDeTeclado();

            int a = 0;
            int b = 0;
          
            System.out.println("Escribe la altura del cuadrado.");
            keyboard.pedirEntradaNumero();
            a = keyboard.getEntrada2();
        
            System.out.println("Escribe el ancho del cuadrado.");
            keyboard.pedirEntradaNumero();
            b = keyboard.getEntrada2();
        
            for (int i = 1; i <= a ; i++){
                for (int j = 1; j <= b; j++){
                    System.out.print("*");
                }
                System.out.println("");
            }
        }
        
        /**
         * Se pide un número, la altura, para hacer un triángulo.
         * 
         * @param a es la altura.
         * 
         */

        public static void Triangle(){
            EntradaDeTeclado keyboard = new EntradaDeTeclado();

            int a = 0;
                       
            System.out.println("Escribe la altura del triángulo.");
            keyboard.pedirEntradaNumero();
            a = keyboard.getEntrada2();
        
           
            for (int i = 1; i <= a ; i++){
                for (int j = 1; j <= i ;j++){
                    System.out.print("*");
                }
                System.out.println("");
            }
        }
        }