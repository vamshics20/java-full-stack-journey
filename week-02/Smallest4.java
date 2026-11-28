import java.util.Scanner;

public class Smallest4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("NUMBER :");
        int a = sc.nextInt();
        System.out.print("NUMBER :");
        int b = sc.nextInt();
        System.out.print("NUMBER :");
        int c = sc.nextInt();
        System.out.print("NUMBER :");
        int d = sc.nextInt();
        int smallest = a;
        if (b < smallest) {
            smallest = b;
        }
        if (c < smallest) {
            smallest = c;
        }
        if (d < smallest) {
            smallest = d;
        }
        System.out.println("SMALLEST NUMBER IS " + smallest);
        sc.close();
    }
}
