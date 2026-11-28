import java.util.Scanner;

public class TimeDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("START HOUR :");
        int startHour = sc.nextInt();
        System.out.print("START MIN :");
        int startMin = sc.nextInt();
        System.out.print("END HOUR :");
        int endHour = sc.nextInt();
        System.out.print("END MIN :");
        int endMin = sc.nextInt();
        int totalStarMin = (startHour * 60) + startMin;
        int totalEndMin = (endHour * 60) + endMin;
        int reamingMin = totalEndMin - totalStarMin;
        int hours = reamingMin / 60;
        int min = reamingMin % 60;
        System.out.println("DURATION : " + hours + " h " + min + " m");
        sc.close();
    }
}
