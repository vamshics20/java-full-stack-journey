import java.util.Scanner;

public class DayAfterN {
    public static void main(String[] args) {
        System.out.print("TODAY NUMBER : ");
        Scanner sc = new Scanner(System.in);
        int today = sc.nextInt();
        System.out.print("N :");
        int n = sc.nextInt();
        int dayAfter = (today + n) % 7;
        if (dayAfter == 0) {
            dayAfter = 7;
        }
        switch (dayAfter) {
            case 1:
                System.out.println("MONDAY");
                break;
            case 2:
                System.out.println("TUESDAY");
                break;
            case 3:
                System.out.println("WEDNESDAY");
                break;
            case 4:
                System.out.println("THURSDAY");
                break;
            case 5:
                System.out.println("FRIDAY");
                break;
            case 6:
                System.out.println("SATURDAY");
                break;
            case 7:
                System.out.println("SUNDAY");
                break;
        }
        sc.close();
    }
}