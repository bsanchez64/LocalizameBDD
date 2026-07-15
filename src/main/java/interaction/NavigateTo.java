package interaction;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Open;
import userInterface.BaseUI;

public class NavigateTo {

    public static Performable page() {
        return Open.browserOn().the(BaseUI.class);
    }
}