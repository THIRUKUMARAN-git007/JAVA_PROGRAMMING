import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number:");
        float num = sc.nextFloat();

        System.out.printf("%.2f",num);

        sc.close();
    }
}