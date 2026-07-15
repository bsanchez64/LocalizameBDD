package question;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class ElementoPresente implements Question<Boolean> {

    private final Target elemento;

    public ElementoPresente(Target elemento) {
        this.elemento = elemento;
    }

    public static Question<Boolean> en(Target elemento) {
        return new ElementoPresente(elemento);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return elemento.resolveFor(actor).isVisible();
    }
}