
import java.util.Scanner;
public class six {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int button = sc.nextInt();
        switch (button) {
            case 1:
                System.out.println("right");
                break;
            case 2:
                System.out.println("left");
                break;
            default:
                System.out.println("Invalid button");
        }
    }
}
