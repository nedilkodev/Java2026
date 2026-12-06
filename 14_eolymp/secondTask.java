import java.util.Scanner;

public class secondTask {
    public static void main(String[] args) {
        // example below, replace it with your solution
        Scanner in = new Scanner(System.in);
        while (in.hasNextInt()) {
            int n = in.nextInt();
            int m = in.nextInt();
            System.out.println(2 * (n + m) + " " + n * m);
        }
    }
}
