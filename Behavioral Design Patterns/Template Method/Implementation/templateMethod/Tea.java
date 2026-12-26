package templateMethod;

public class Tea extends Beverage {

    @Override
    protected void Brew() {
        System.out.println("Steeping tea.");
    }

    @Override
    protected void AddCondiments() {
        System.out.println("Adding lemon.");
    }
}