package composite.alertable.impl;

import composite.Alert;
import composite.alertable.Alertable;

public class Smartwatch implements Alertable {
    @Override
    public void TriggerAlert(Alert alert) {
        System.out.printf("Smartwatch triggered the alert \"%s\"%n", alert.GetMessage());

    }
}
