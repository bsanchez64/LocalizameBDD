package stepsDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import org.openqa.selenium.WebDriver;
import question.ElementoPresente;
import task.BuscarGoogleBasicTask;
import userInterface.BaseUI;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static userInterface.BaseUI.BTN_LOGO;

public class BuscarGoogleBasicStepdefinition {

    private Actor testActor;

    @Managed
    WebDriver driver;

    @Before
    public void setStage() {
        testActor = Actor.named("Juan").can(BrowseTheWeb.with(driver));
    }

    @Given("Ingresa a google")
    public void ingresaAGoogle() {
        testActor.attemptsTo(
                Open.url("https://www.google.com")
        );
    }

    @When("Ingrese lo que quiere buscar")
    public void ingreseLoBuscar() throws InterruptedException {
        testActor.attemptsTo(
                BuscarGoogleBasicTask.Buscar()
        );
        Thread.sleep(10000);
    }

    @Then("Valida los resultado")
    public void validaLosResultado() throws InterruptedException {
        testActor.should(
                seeThat("el logo esta presente",
                        ElementoPresente.en(BTN_LOGO)
                )
        );
        Thread.sleep(3000);
    }
}