import java.util.Scanner;

public class IncomeTax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("SALARY : ");
        long salary = sc.nextLong();
        long tax;
        if (salary <= 300000) {
            tax = 0;
        } else if (salary <= 700000) {
            tax = (salary - 300000) * 5 / 100;
        } else {
            tax = 20000 + (salary - 700000) * 10 / 100;
        }
        System.out.println("SALARY : " + salary);
        System.out.println("TAX : " + tax);
        sc.close();
    }
}