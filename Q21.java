import java.util.Scanner;

public class Q21 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        int num=sc.nextInt();
       
        String word =sc.nextLine();
        System.out.println("ROLL NO:"+num+", NAME:"+word);

        sc.close();
    }
}