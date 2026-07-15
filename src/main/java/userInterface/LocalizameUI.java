package userInterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

@DefaultUrl("http://localhost:8080")
public class LocalizameUI extends PageObject {

    // ===== LOGIN =====
    public static final Target INP_EMAIL =
            Target.the("Campo email").located(By.id("email"));

    public static final Target INP_PASSWORD =
            Target.the("Campo contrasena").located(By.id("password"));

    public static final Target BTN_INICIAR_SESION =
            Target.the("Boton iniciar sesion").located(By.cssSelector("button[type='submit']"));

    // ===== DASHBOARD =====
    public static final Target LBL_DASHBOARD =
            Target.the("Dashboard").located(By.cssSelector("nav, h1, .dashboard"));

    // ===== CERRAR SESION =====
    public static final Target BTN_CERRAR_SESION =
            Target.the("Cerrar sesion").located(By.cssSelector("a[href*='logout'], form[action*='logout'] button"));

    // ===== MENSAJE DE ERROR =====
    public static final Target LBL_ERROR =
            Target.the("Mensaje de error").located(By.cssSelector(".alert, .error, .alert-danger"));

    // ===== MENU VEHICULOS =====
    public static final Target LNK_VEHICULOS =
            Target.the("Link vehiculos").located(By.cssSelector("a[href*='vehicle'], a[href*='vehiculo']"));

    // ===== TABLA O LISTA =====
    public static final Target TBL_LISTA =
            Target.the("Lista de registros").located(By.cssSelector("table, .list, tbody"));
}