package com.demo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class InventoryPage {
    
    public static final Target CONTENEDOR_INVENTARIO = Target.the("Contenedor del inventario de productos")
            .located(By.id("inventory_container"));
    
    public static final Target TITULO_PRODUCTOS = Target.the("Título de productos")
            .located(By.className("title"));
    
    public static final Target LISTA_PRODUCTOS = Target.the("Lista de productos")
            .located(By.className("inventory_list"));
    
    // Elementos del carrito
    public static final Target BADGE_CARRITO = Target.the("Badge del carrito con cantidad")
            .located(By.className("shopping_cart_badge"));
    
    public static final Target ICONO_CARRITO = Target.the("Icono del carrito de compras")
            .located(By.id("shopping_cart_container"));
    
    // Target dinámico para botón de agregar al carrito por nombre de producto
    public static Target BOTON_ADD_TO_CART_POR_NOMBRE(String nombreProducto) {
        return Target.the("Botón agregar al carrito para " + nombreProducto)
                .locatedBy("//div[text()='{0}']/ancestor::div[@class='inventory_item_description']//button")
                .of(nombreProducto);
    }
}
