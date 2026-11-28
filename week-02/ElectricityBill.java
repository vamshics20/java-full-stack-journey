import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("NUMBER OF UNITS USED : ");
        int units = sc.nextInt();
        int rate = 0;
        if (units <= 100) {
            System.out.println(2);
        } else {
            System.out.println("$8");
        }
        System.out.println("units:" + units);
        System.out.println("rate : " + rate);
    }
}