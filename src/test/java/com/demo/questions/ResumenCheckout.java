package com.demo.questions;

import com.demo.ui.CheckoutStepTwoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;

public class ResumenCheckout implements Question<Boolean> {
    
    public static ResumenCheckout esVisible() {
        return new ResumenCheckout();
    }
    
    @Override
    public Boolean answeredBy(Actor actor) {
        return Visibility.of(CheckoutStepTwoPage.CONTENEDOR_RESUMEN).answeredBy(actor);
    }
}
