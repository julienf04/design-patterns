package composite.alertable.impl;

import composite.Alert;
import composite.alertable.Alertable;

public class PC implements Alertable {
    @Override
    public void TriggerAlert(Alert alert) {
        System.out.printf("PC triggered the alert \"%s\"%n", alert.GetMessage());
    }
}
