package task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import userInterface.BaseUI;

public class BuscarGoogleBasicTask implements Task {

    public static BuscarGoogleBasicTask Buscar() {
        return new BuscarGoogleBasicTask();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Enter.theValue("Pinguino").into(BaseUI.INP_BUSCAR).performAs(actor);
        Click.on(BaseUI.BTN_BUSCAR).performAs(actor);
    }
}