public class ShoppingApplication {

    public static void main(String[] args) {

        Welcome welcome = () ->
            System.out.println("Welcome to Smart Shopping!");

        GST gst = price -> price * 18 / 100;

        TotalBill totalBill = (price, quantity) ->
            price * quantity;

        Discount discount = amount -> amount * 10 / 100;

        FinalAmount finalAmount = amount -> {
            double gstAmount = gst.calculate(amount);
            double discountAmount = discount.calculate(amount);
            return amount + gstAmount - discountAmount;
        };

        double productPrice = 1500;
        int quantity = 2;

        welcome.display();

        double total = totalBill.calculate(productPrice, quantity);
        double gstAmount = gst.calculate(total);
        double discountAmount = discount.calculate(total);
        double payable = finalAmount.calculate(total);

        System.out.println("\n------ SHOPPING BILL ------");
        System.out.println("Product Price : Rs." + productPrice);
        System.out.println("Quantity      : " + quantity);
        System.out.println("Total Bill    : Rs." + total);
        System.out.println("GST (18%)     : Rs." + gstAmount);
        System.out.println("Discount (10%): Rs." + discountAmount);
        System.out.println("---------------------------");
        System.out.println("Final Amount  : Rs." + payable);
    }
}

@FunctionalInterface
interface Welcome {
    void display();
}

@FunctionalInterface
interface GST {
    double calculate(double price);
}

@FunctionalInterface
interface TotalBill {
    double calculate(double price, int quantity);
}

@FunctionalInterface
interface Discount {
    double calculate(double amount);
}

@FunctionalInterface
interface FinalAmount {
    double calculate(double amount);
}