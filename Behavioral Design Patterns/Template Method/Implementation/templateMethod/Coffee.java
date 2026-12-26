package templateMethod;

public class Coffee extends Beverage {

    @Override
    protected void Brew() {
        System.out.println("Brewing coffee using a filter.");
    }

    @Override
    protected void AddCondiments() {
        System.out.println("Adding sugar and milk.");
    }
}