import java.util.Scanner;

public class Bonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("WHAT IS YOUR SALARY :");
        double salary = sc.nextDouble();
        double bonus = 0;
        if (salary >= 30000) {
            bonus = (salary * 5 / 100);
        } else {
            bonus = 2000;
        }
        double total = (salary + bonus);
        System.out.println("SALARY :" + salary);
        System.out.println("BONUS :" + bonus);
        System.out.println("TOTAL :" + total);
        sc.close();

    }
}