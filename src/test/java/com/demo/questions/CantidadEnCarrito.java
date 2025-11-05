package com.demo.questions;

import com.demo.ui.InventoryPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;

public class CantidadEnCarrito implements Question<Integer> {
    
    public static CantidadEnCarrito es() {
        return new CantidadEnCarrito();
    }
    
    @Override
    public Integer answeredBy(Actor actor) {
        // Si el badge del carrito es visible, obtener su texto
        if (Visibility.of(InventoryPage.BADGE_CARRITO).answeredBy(actor)) {
            String texto = Text.of(InventoryPage.BADGE_CARRITO).answeredBy(actor);
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                return 0;
            }
        }
        // Si no hay badge visible, el carrito está vacío
        return 0;
    }
}
