package templateMethod;

public abstract class Beverage {

    public final void PrepareBeverage() {
        BoilWater();
        Brew();
        PourIntoCup();
        AddCondiments();
    }

    private void BoilWater() {
        System.out.println("Boiling water.");
    }

    private void PourIntoCup() {
        System.out.println("Pouring beverage into cup.");
    }

    protected abstract void Brew();

    protected abstract void AddCondiments();
}