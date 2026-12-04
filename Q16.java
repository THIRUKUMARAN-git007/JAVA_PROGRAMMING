import java.util.Scanner;

public class Q16 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter char:");
        char num =sc.next().charAt(0);

        System.out.println("\'"+num+"\'");

        sc.close();
    }
}