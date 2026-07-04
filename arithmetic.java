import java.util.Scanner;
public class arithmetic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 20;
        int b = 10;
        System.out.println("Addition  " + (a + b));
        System.out.println("Subtraction  " + (a - b));
        System.out.println("Multiplication  " + (a * b));
        System.out.println("Division  " + (a % b));
        System.out.println("Modules  " + (a / b));
        a++;
        System.out.println("After Increment = " + a);
        b--;
        System.out.println("After Decrement = " + b);
    }
}
