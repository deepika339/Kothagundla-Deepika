import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of a: ");
        int a = sc.nextInt();

        int odd = 1;

        for (int i = 1; i <= a; i++) {
            System.out.print(odd);
            if (i < a) {
                System.out.print(", ");
            }
            odd = odd + 2;
        }
    }
}
