import java.util.Scanner;

public class Largest4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER FIRST NUMBER :");
        int first = sc.nextInt();
        System.out.print("ENTER SECOND NUMBER :");
        int second = sc.nextInt();
        System.out.print("ENTER THIRD NUMBER :");
        int third = sc.nextInt();
        System.out.print(" ENTER FOURTH NUMBER :");
        int fourth = sc.nextInt();
        int largest = first;
        if (second > largest) {
            largest = second;
        }
        if (third > largest) {
            largest = third;
        }
        if (fourth > largest) {
            largest = fourth;
        }
        System.out.println("LARGEST NUMBER IS " + largest);
        sc.close();
    }
}
