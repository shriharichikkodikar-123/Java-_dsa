import java.util.Scanner;
public class five {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        int button = sc.nextInt();
        if (button == 1) {
            System.out.println("right");
        } else if (button == 2) {
            System.out.println("left");
        } else {
            System.out.println("Invalid button");
        }
    }
}
