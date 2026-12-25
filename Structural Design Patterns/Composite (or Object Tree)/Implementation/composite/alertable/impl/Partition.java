package composite.alertable.impl;

import composite.Alert;
import composite.alertable.Alertable;
import java.util.ArrayList;
import java.util.List;

public class Partition implements Alertable {

    List<Alertable> children = new ArrayList<Alertable>();
    String name;


    public Partition(String name) {
        this.name = name;
    }

    @Override
    public void TriggerAlert(Alert alert) {
        System.out.printf("Triggering alert \"%s\" for \"%s\"%n",
            alert.GetMessage(), name);

        for (Alertable child : children) {
            child.TriggerAlert(alert);
        }

        System.out.printf("Alert \"%s\" triggered for \"%s\"%n",
            alert.GetMessage(), name);
    }

    public List<Alertable> GetChildren() {
        return children;
    }

    public String GetName() {
        return name;
    }

    public void SetName(String name) {
        this.name = name;
    }
}
