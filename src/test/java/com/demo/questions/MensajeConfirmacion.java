package com.demo.questions;

import com.demo.ui.CheckoutCompletePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class MensajeConfirmacion implements Question<String> {
    
    private final TipoMensaje tipoMensaje;
    
    public enum TipoMensaje {
        TITULO,
        DESCRIPCION
    }
    
    public MensajeConfirmacion(TipoMensaje tipoMensaje) {
        this.tipoMensaje = tipoMensaje;
    }
    
    public static MensajeConfirmacion delTitulo() {
        return new MensajeConfirmacion(TipoMensaje.TITULO);
    }
    
    public static MensajeConfirmacion deDescripcion() {
        return new MensajeConfirmacion(TipoMensaje.DESCRIPCION);
    }
    
    @Override
    public String answeredBy(Actor actor) {
        switch (tipoMensaje) {
            case TITULO:
                return Text.of(CheckoutCompletePage.TITULO_COMPLETO).answeredBy(actor);
            case DESCRIPCION:
                return Text.of(CheckoutCompletePage.MENSAJE_CONFIRMACION).answeredBy(actor);
            default:
                return "";
        }
    }
}
