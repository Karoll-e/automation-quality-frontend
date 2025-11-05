package com.demo.questions;

import com.demo.ui.CheckoutStepTwoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;

public class TotalCompra implements Question<String> {
    
    public static TotalCompra esVisible() {
        return new TotalCompra();
    }
    
    @Override
    public String answeredBy(Actor actor) {
        if (Visibility.of(CheckoutStepTwoPage.TOTAL).answeredBy(actor)) {
            return Text.of(CheckoutStepTwoPage.TOTAL).answeredBy(actor);
        }
        return "";
    }
}
