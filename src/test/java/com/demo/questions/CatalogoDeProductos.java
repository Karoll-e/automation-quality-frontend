package com.demo.questions;

import com.demo.ui.InventoryPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;

public class CatalogoDeProductos implements Question<Boolean> {
    
    public static CatalogoDeProductos esVisible() {
        return new CatalogoDeProductos();
    }
    
    @Override
    public Boolean answeredBy(Actor actor) {
        return Visibility.of(InventoryPage.CONTENEDOR_INVENTARIO).answeredBy(actor);
    }
}
