package com.demo.tasks;

import com.demo.ui.CheckoutCompletePage;
import com.demo.ui.CheckoutStepTwoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class FinalizarCompra implements Task {
    
    public static FinalizarCompra ahora() {
        return new FinalizarCompra();
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            WaitUntil.the(CheckoutStepTwoPage.BOTON_FINISH, isVisible()).forNoMoreThan(10).seconds(),
            Click.on(CheckoutStepTwoPage.BOTON_FINISH),
            WaitUntil.the(CheckoutCompletePage.CONTENEDOR_COMPLETE, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
