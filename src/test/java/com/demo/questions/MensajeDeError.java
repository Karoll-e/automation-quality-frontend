package com.demo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MensajeDeError implements Question<String> {
    
    private static final Target CONTENEDOR_ERROR = Target.the("Contenedor de mensaje de error")
            .located(By.cssSelector("[data-test='error']"));
    
    public static MensajeDeError mostrado() {
        return new MensajeDeError();
    }
    
    @Override
    public String answeredBy(Actor actor) {
        return Text.of(CONTENEDOR_ERROR).answeredBy(actor);
    }
}
