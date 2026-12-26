public class ExceptionDemo {
    public static void main(String[] args) {
        
        try {
            int a = 10;
            int b = 0;  
            int result = a / b;  
            System.out.println("Result: " + result);
        } 
        catch (ArithmeticException e){
            System.out.println("Division by zero is not allowed.");
        }

        try{
            int[] numbers = {1, 2, 3};
            System.out.println("Accessing element at index 5: " + numbers[5]); 
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index accessed.");
        }
        System.out.println("Program continue.");
    }
}
