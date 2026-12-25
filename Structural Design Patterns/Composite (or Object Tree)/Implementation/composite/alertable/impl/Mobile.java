package composite.alertable.impl;

import composite.Alert;
import composite.alertable.Alertable;

public class Mobile implements Alertable {
    @Override
    public void TriggerAlert(Alert alert) {
        System.out.printf("Mobile triggered the alert \"%s\"%n", alert.GetMessage());
    }
}
