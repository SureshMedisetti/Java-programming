import java.util.Scanner;

public class ModernSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number b/w 1 to 4 : ");
        int choice = sc.nextInt();
        String result = switch(choice){
            case 1 -> "Hi!";
            case 2 -> "Hello!";
            case 3 -> "Yoo!";
            case 4 -> "Whats up!";
            default -> "Good Bye!";
        };
        System.out.println(result);
        sc.close();
    }
}
