package com.demo.questions;

import com.demo.ui.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;

public class ProductoEnCarrito implements Question<Boolean> {
    
    private final String nombreProducto;
    
    public ProductoEnCarrito(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }
    
    public static ProductoEnCarrito conNombre(String nombreProducto) {
        return new ProductoEnCarrito(nombreProducto);
    }
    
    @Override
    public Boolean answeredBy(Actor actor) {
        return Visibility.of(CartPage.ITEM_POR_NOMBRE(nombreProducto)).answeredBy(actor);
    }
}
