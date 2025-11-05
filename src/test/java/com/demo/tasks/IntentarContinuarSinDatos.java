package com.demo.tasks;

import com.demo.ui.CheckoutStepOnePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IntentarContinuarSinDatos implements Task {
    
    public static IntentarContinuarSinDatos enCheckout() {
        return new IntentarContinuarSinDatos();
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            WaitUntil.the(CheckoutStepOnePage.BOTON_CONTINUE, isVisible()).forNoMoreThan(10).seconds(),
            Click.on(CheckoutStepOnePage.BOTON_CONTINUE),
            WaitUntil.the(CheckoutStepOnePage.MENSAJE_ERROR, isVisible()).forNoMoreThan(5).seconds()
        );
    }
}
