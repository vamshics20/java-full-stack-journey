import java.util.Scanner;

public class StudentReport {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("WHAT IS YOUR NAME :");
        String name = sc.nextLine();
        System.out.print("MARKS IN MATHS : ");
        int m1 = sc.nextInt();
        System.out.print("MARKS IN SCIENCE : ");
        int m2 = sc.nextInt();
        System.out.print("MARKS IN SOCIAL : ");
        int m3 = sc.nextInt();
        int total = m1 + m2 + m3;
        double avg = (double) total / 3;
        char grade;
        if (avg >= 90) {
            grade = 'A';
        } else if (total >= 75) {
            grade = 'B';
        } else if (total >= 50) {
            grade = 'C';
        } else {
            grade = 'F';
        }
        String result = (m1 < 35 || m2 < 35 || m3 < 35) ? "FAIL" : "PASS";
        System.out.println("NAME : " + name);
        System.out.println("GRADE : " + grade);
        System.out.println("TOTAL MARKS :" + total);
        System.out.println("AVERAGE :" + avg);
        System.out.println("RESULT : " + result);
        sc.close();
    }
}