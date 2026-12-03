public class Main {
    public static void main (String[]args){
        Keyboard keyboard = new Keyboard();

        String name = "";
        int option = 0;
        boolean running = true;
        
        System.out.println("Welcome to the programme. Before you begin, what's your name?");
        keyboard.requestTextInput();
        name = keyboard.getInput1();
        
        System.out.println("Nice to me you, " + name + ".");
        System.out.println();
        System.out.println("I present you with the options menu, where you can choose which game you are going to play.");
        System.out.println();
        
        while (running) {
        System.out.println("M E N U:");
        System.out.println("1. Compare two numbers");
        System.out.println("2. Even or odd");
        System.out.println("3. Perform an operation with two numbers");
        System.out.println("4. Height and width of a square");
        System.out.println("5. Height of a triangle");
        System.out.println("6. Exit");
        System.out.println();
        
        System.out.println("Choose an option:");
        keyboard.requestNumberInput();
        option = keyboard.getInput2();
        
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
                System.out.println("Thank you for playing. See you soon!");
                running = false;
                break;
            
            default:
                System.out.println("Invalid input. Try again.");
                System.out.println();
                break;
        }
    
    }         
        }

        // METHODS

        /**
             * Compare two integers and determine whether a is greater than, less than, or equal to b.
             * 
             * @param a is the first integer entered using the keyboard.
             * @param b is the second integer entered using the keyboard.
             * 
             */

        public static void CompareNumbers(){
            Keyboard keyboard = new Keyboard();

            int a = 0;
            int b = 0;
        
            System.out.println("Write an integer.");
            keyboard.requestNumberInput();
            a = keyboard.getInput2();
        
            System.out.println("Write a second integer.");
            keyboard.requestNumberInput();
            b = keyboard.getInput2();
        
            if (a > b){
                System.out.println(a + " is greater than " + b + ".");

            }else if (a < b){
                System.out.println(a + " is less than " + b +".");

            }else {
                System.out.println("The numbers are equal.");
            }
        }
        
        /**
         * Indicates if the number is even or odd.
         * 
         * @param a is the first integer entered using the keyboard.
         * 
         */

        public static void EvenOdd(){
            Keyboard keyboard = new Keyboard();

            int num = 0; 
                
            System.out.println("Write an integer.");
            keyboard.requestNumberInput();
            num = keyboard.getInput2();
        
            if (num % 2 == 0){
            
                System.out.println(num + " is even.");
            }else {
                System.out.println(num + " is odd.");}
        }
       
        /**
         * Two numbers and a mathematical operator are requested using the keyboard to perform the calculation.
         * 
         * @param a is the first number requested.
         * @param b is the second number requested.
         * 
         */

        public static void Operation(){
            Keyboard keyboard = new Keyboard();

            int a = 0;
            int b = 0;
        
            String op = ""; 
        
            double result = 0;
        
            System.out.println("Write an integer.");
            keyboard.requestNumberInput();
            a = keyboard.getInput2();
        
            System.out.println("Write a second integer.");
            keyboard.requestNumberInput();
            b = keyboard.getInput2();
        
            System.out.println("Enter + to add, - to subtract, * to multiply and / to divide.");
            keyboard.requestTextInput();
            op = keyboard.getInput1();
                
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
                            System.out.println("You can't divide by 0.");
                            return;
                        }break;
                    
                    default:
                        System.out.println("Invalid operation. Try again.");
                        return;
            }
            System.out.println("The result is " + result + ".");
        }
        
        /**
         * Two numbers are requested, the height and the width, to make a square.
         * 
         * @param a is the height.
         * @param b is the width.
         * 
         */

        public static void Square(){
            Keyboard keyboard = new Keyboard();

            int a = 0;
            int b = 0;
          
            System.out.println("Write the height of the square.");
            keyboard.requestNumberInput();
            a = keyboard.getInput2();
        
            System.out.println("Write the width of the square.");
            keyboard.requestNumberInput();
            b = keyboard.getInput2();
        
            for (int i = 1; i <= a ; i++){
                for (int j = 1; j <= b; j++){
                    System.out.print("*");
                }
                System.out.println("");
            }
        }
        
        /**
         * A number is requested, the height, to make a triangle.
         * 
         * @param a is the height.
         * 
         */

        public static void Triangle(){
            Keyboard keyboard = new Keyboard();

            int a = 0;
                       
            System.out.println("Write the height of the triangle.");
            keyboard.requestNumberInput();
            a = keyboard.getInput2();
        
           
            for (int i = 1; i <= a ; i++){
                for (int j = 1; j <= i ;j++){
                    System.out.print("*");
                }
                System.out.println("");
            }
        }
        }