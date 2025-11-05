package com.demo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CartPage {
    
    public static final Target CONTENEDOR_CARRITO = Target.the("Contenedor del carrito")
            .located(By.id("cart_contents_container"));
    
    public static final Target LISTA_ITEMS_CARRITO = Target.the("Lista de items en el carrito")
            .located(By.className("cart_list"));
    
    public static final Target BOTON_CHECKOUT = Target.the("Botón para proceder al checkout")
            .located(By.id("checkout"));
    
    public static final Target BOTON_CONTINUE_SHOPPING = Target.the("Botón continuar comprando")
            .located(By.id("continue-shopping"));
    
    // Target dinámico para verificar producto específico en el carrito
    public static Target ITEM_POR_NOMBRE(String nombreProducto) {
        return Target.the("Item " + nombreProducto + " en el carrito")
                .locatedBy("//div[@class='cart_item']//div[@class='inventory_item_name' and text()='{0}']")
                .of(nombreProducto);
    }
    
    // Target para obtener todos los items del carrito
    public static final Target ITEMS_CARRITO = Target.the("Todos los items en el carrito")
            .located(By.className("cart_item"));
}
