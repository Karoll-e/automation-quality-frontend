package com.demo.questions;

import com.demo.ui.CheckoutStepOnePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class MensajeError implements Question<String> {
    
    public static MensajeError enCheckout() {
        return new MensajeError();
    }
    
    @Override
    public String answeredBy(Actor actor) {
        return Text.of(CheckoutStepOnePage.MENSAJE_ERROR).answeredBy(actor);
    }
}
