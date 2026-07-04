import java.util.Scanner;
public class array 
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[6];
        System.out.println("Enter 6 elements:");
        for (int i = 0;i < 6; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Array elements are:");
        for (int i = 0;i < 5; i++) 
        {
            System.out.print(arr[i] + "                                       ");
        }
        sc.close();
    }
}