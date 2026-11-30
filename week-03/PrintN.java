import java.util.Scanner;

public class PrintN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER NUMBER N : ");
        int numberN = sc.nextInt();
        for (int i = 1; i <= numberN; i++) {
            System.out.println(i);
        }
        sc.close();
    }
}
