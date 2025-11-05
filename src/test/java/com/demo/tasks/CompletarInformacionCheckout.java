package com.demo.tasks;

import com.demo.ui.CheckoutStepOnePage;
import com.demo.ui.CheckoutStepTwoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompletarInformacionCheckout implements Task {
    
    private final String firstName;
    private final String lastName;
    private final String postalCode;
    
    public CompletarInformacionCheckout(String firstName, String lastName, String postalCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
    }
    
    public static CompletarInformacionCheckout conDatos(String firstName, String lastName, String postalCode) {
        return new CompletarInformacionCheckout(firstName, lastName, postalCode);
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            WaitUntil.the(CheckoutStepOnePage.CAMPO_FIRST_NAME, isVisible()).forNoMoreThan(10).seconds(),
            Enter.theValue(firstName).into(CheckoutStepOnePage.CAMPO_FIRST_NAME),
            Enter.theValue(lastName).into(CheckoutStepOnePage.CAMPO_LAST_NAME),
            Enter.theValue(postalCode).into(CheckoutStepOnePage.CAMPO_POSTAL_CODE),
            Click.on(CheckoutStepOnePage.BOTON_CONTINUE),
            WaitUntil.the(CheckoutStepTwoPage.CONTENEDOR_RESUMEN, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
