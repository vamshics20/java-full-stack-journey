import java.util.Scanner;

public class MobileRecharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("DATA USED :");
        int data = sc.nextInt();
        int gb = data / 1024;
        int mb = data % 1024;
        if (data > 1536) {
            int overlimit = (data - 1536);
            System.out.println("OVER LIMIT BY :" + overlimit);
        } else {
            System.out.println("IN LIMIT");
        }
        System.out.println("GB USED :" + gb);
        System.out.println("MB USED :" + mb);
        sc.close();

    }
}