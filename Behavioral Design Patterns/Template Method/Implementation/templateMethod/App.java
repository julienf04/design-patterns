package templateMethod;

public class App {

    public static void main(String[] args) {

        // Prepare tea.
        Beverage tea = new Tea();

        System.out.println("Preparing tea:");
        tea.PrepareBeverage();

        System.out.println();

        // Prepare coffee.
        Beverage coffee = new Coffee();

        System.out.println("Preparing coffee:");
        coffee.PrepareBeverage();
    }
}