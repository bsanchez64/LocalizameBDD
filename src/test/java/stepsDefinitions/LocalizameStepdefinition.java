package stepsDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import org.openqa.selenium.WebDriver;
import question.ElementoPresente;
import userInterface.LocalizameUI;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

public class LocalizameStepdefinition {

    private Actor actor;

    @Managed
    WebDriver driver;

    @Before
    public void configurar() {
        actor = Actor.named("Usuario").can(BrowseTheWeb.with(driver));
    }

    @Given("el usuario esta en la pagina de login de Localizame")
    public void elUsuarioEstaEnLogin() {
        actor.attemptsTo(Open.url("http://localhost:8080"));
    }

    @When("ingresa el correo {string} y la contrasena {string}")
    public void ingresaCredenciales(String email, String contrasena) throws InterruptedException {
        Enter.theValue(email).into(LocalizameUI.INP_EMAIL).performAs(actor);
        Enter.theValue(contrasena).into(LocalizameUI.INP_PASSWORD).performAs(actor);
        Click.on(LocalizameUI.BTN_INICIAR_SESION).performAs(actor);
        Thread.sleep(2000);
    }

    @Then("debe ver el dashboard del sistema")
    public void debeVerDashboard() {
        actor.should(seeThat("el dashboard es visible",
                ElementoPresente.en(LocalizameUI.LBL_DASHBOARD), is(true)));
    }

    @Then("debe ver un mensaje de error")
    public void debeVerMensajeError() {
        actor.should(seeThat("el mensaje de error es visible",
                ElementoPresente.en(LocalizameUI.LBL_ERROR), is(true)));
    }

    @Given("el usuario ha iniciado sesion en Localizame con {string} y {string}")
    public void elUsuarioHaIniciadoSesion(String email, String contrasena) throws InterruptedException {
        actor.attemptsTo(Open.url("http://localhost:8080"));
        Enter.theValue(email).into(LocalizameUI.INP_EMAIL).performAs(actor);
        Enter.theValue(contrasena).into(LocalizameUI.INP_PASSWORD).performAs(actor);
        Click.on(LocalizameUI.BTN_INICIAR_SESION).performAs(actor);
        Thread.sleep(2000);
    }

    @When("hace clic en cerrar sesion")
    public void haceCerrarSesion() throws InterruptedException {
        Click.on(LocalizameUI.BTN_CERRAR_SESION).performAs(actor);
        Thread.sleep(2000);
    }

    @Then("es redirigido al login")
    public void esRedirigidoAlLogin() {
        actor.should(seeThat("el boton de login es visible",
                ElementoPresente.en(LocalizameUI.BTN_INICIAR_SESION), is(true)));
    }

    @When("navega al modulo de vehiculos")
    public void navegaVehiculos() throws InterruptedException {
        Click.on(LocalizameUI.LNK_VEHICULOS).performAs(actor);
        Thread.sleep(2000);
    }

    @Then("debe ver el listado de vehiculos")
    public void debeVerListadoVehiculos() {
        actor.should(seeThat("la lista de vehiculos es visible",
                ElementoPresente.en(LocalizameUI.TBL_LISTA), is(true)));
    }
}