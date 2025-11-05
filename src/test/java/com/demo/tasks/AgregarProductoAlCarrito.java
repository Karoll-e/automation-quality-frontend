package com.demo.tasks;

import com.demo.ui.InventoryPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class AgregarProductoAlCarrito implements Task {
    
    private final String nombreProducto;
    
    public AgregarProductoAlCarrito(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }
    
    public static AgregarProductoAlCarrito conNombre(String nombreProducto) {
        return new AgregarProductoAlCarrito(nombreProducto);
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            WaitUntil.the(InventoryPage.BOTON_ADD_TO_CART_POR_NOMBRE(nombreProducto), isClickable())
                .forNoMoreThan(10).seconds(),
            Click.on(InventoryPage.BOTON_ADD_TO_CART_POR_NOMBRE(nombreProducto)),
            WaitUntil.the(InventoryPage.BADGE_CARRITO, isVisible())
                .forNoMoreThan(5).seconds()
        );
    }
}
