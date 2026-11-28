import java.util.Scanner;

public class Ticket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("what is your age:");
        int age = sc.nextInt();
        int ticketprice = 0;
        if (age <= 12) {
            ticketprice = 100;
            System.out.println(ticketprice);
        } else if (age > 12) {
            ticketprice = 200;
            System.out.println(ticketprice);
        }
        System.out.println("AGE :" + age);
        System.out.println("TICKET PRICE :" + ticketprice);
        sc.close();
    }
}