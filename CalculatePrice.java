import java.util.Scanner;

public class CalculatePrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double costPrice = sc.nextDouble();
        double profit = sc.nextDouble();

        double sellingPrice = costPrice + (costPrice * profit / 100);

        System.out.println("Selling Price = " + sellingPrice);
    }
}