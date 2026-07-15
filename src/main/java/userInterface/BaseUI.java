package userInterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.annotations.DefaultUrl;
import org.openqa.selenium.By;

@DefaultUrl("https://www.google.com")
public class BaseUI extends PageObject {

    public static final Target INP_BUSCAR =
            Target.the("Campo de busqueda").located(By.name("q"));

    public static final Target BTN_BUSCAR =
            Target.the("Boton buscar").locatedBy("(//input[@name='btnK'])[1]");

    // Validamos los resultados de búsqueda en lugar del logo
    public static final Target BTN_LOGO =
            Target.the("Resultados de busqueda").located(By.id("search"));
}