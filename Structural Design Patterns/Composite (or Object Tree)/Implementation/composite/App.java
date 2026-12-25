package composite;

import composite.alertable.Alertable;
import composite.alertable.impl.*;
import composite.alertable.impl.Partition;

public class App {
    public static void main(String[] args) {

        // Instantiate example objects.
        Partition world = new Partition("World");
        Partition America = new Partition("America");
        Partition Argentina = new Partition("Argentina");
        Partition Buenos_Aires = new Partition("Buenos Aires");
        Alertable device1 = new Mobile();
        Alertable device2 = new PC();
        Alertable device3 = new Smartwatch();
        Alertable device4 = new Smartwatch();


        // Configure example objects.
        world.GetChildren().add(America);
        America.GetChildren().add(Argentina);
        Argentina.GetChildren().add(Buenos_Aires);
        Buenos_Aires.GetChildren().add(device1);
        Buenos_Aires.GetChildren().add(device2);
        Buenos_Aires.GetChildren().add(device3);
        Buenos_Aires.GetChildren().add(device4);


        // Trigger an alert on the example.
        // Make magic with the Composite Pattern.
        Alert alert = new Alert("Example alert");
        world.TriggerAlert(alert);
    }
}
