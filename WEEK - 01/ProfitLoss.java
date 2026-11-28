import java.util.Scanner;

public class ProfitLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("COST PRICE : ");
        int cp = sc.nextInt();
        System.out.print("SELLING PRICE:");
        int sp = sc.nextInt();
        int loss;
        int profit;
        double profitPer;
        double lossPer;
        if (sp > cp) {
            profit = sp - cp;
            profitPer = ((double) profit / cp * 100);
            System.out.println("PROFIT AMOUNT IS  " + profit);
            System.out.println("PROFIT PERCENT IS   " + profitPer + "%");
        } else if (cp > sp) {
            loss = cp - sp;
            lossPer = ((double) loss / cp * 100);
            System.out.println("LOSS AMOUNT IS " + loss);
            System.out.println("LOSS PERCENT IS " + lossPer + "%");
        } else {
            System.out.println("NO PROFIT NO LOSS");
        }
        sc.close();
    }
}

