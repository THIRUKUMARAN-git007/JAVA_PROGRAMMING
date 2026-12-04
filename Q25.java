import java.util.Scanner;

public class Q25 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
       System.out.println("ENter your address:");
        String door_no =sc.nextLine();
        String city =sc.nextLine();
        String state =sc.nextLine();
        System.out.println(door_no+"\n"+city+"\n"+state);
        

        sc.close();
    }
}