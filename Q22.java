import java.util.Scanner;

public class Q22 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER YOUR MARKS:");
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        int num3=sc.nextInt();
        int num4=sc.nextInt();
        int num5=sc.nextInt();
        System.out.println("TAMIL"+num1);
        System.out.println("ENGLISH"+num2);
        System.out.println("MATHS"+num3);
        System.out.println("SCIENCE"+num4);
        System.out.println("SOCIAL;"+num5);
        sc.close();
    }
}