import java.util.Scanner;

public class LibraryFee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("DAYS BEEN : ");
        int returndate = sc.nextInt();
        int latedays = returndate - 10;
        int latefee = 0;
        if (returndate <= 10) {
            System.out.println("NO FEE");
        } else if (latedays > 10 && latedays <= 15) {
            latefee = 5 * latedays;
            System.out.println(latefee);
        } else if (latedays > 15) {
            latefee = 10 * latedays;
            System.out.println(latefee);
        }
        System.out.println("LATE DATE : " + latedays);
        System.out.println("LATE FEE :" + latefee);
        sc.close();
    }
}