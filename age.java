import java.util.Scanner;
public class age
{
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the Age : ");
    int num = sc.nextInt();
    if(num >=18)
    {
        System.out.println(num+ "age is Adult");
    }
    else
    {
        System.out.println(num+ "age is not a Adult");
    }
    sc.close();
    }
}