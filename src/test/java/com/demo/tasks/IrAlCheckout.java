package com.demo.tasks;

import com.demo.ui.CartPage;
import com.demo.ui.CheckoutStepOnePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IrAlCheckout implements Task {
    
    public static IrAlCheckout desdeElCarrito() {
        return new IrAlCheckout();
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(CartPage.BOTON_CHECKOUT),
            WaitUntil.the(CheckoutStepOnePage.CONTENEDOR_CHECKOUT, isVisible())
                .forNoMoreThan(10).seconds()
        );
    }
}
