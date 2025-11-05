package com.demo.tasks;

import com.demo.ui.CartPage;
import com.demo.ui.InventoryPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IrAlCarrito implements Task {
    
    public static IrAlCarrito paraVerProductos() {
        return new IrAlCarrito();
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(InventoryPage.ICONO_CARRITO),
            WaitUntil.the(CartPage.CONTENEDOR_CARRITO, isVisible())
                .forNoMoreThan(10).seconds()
        );
    }
}
