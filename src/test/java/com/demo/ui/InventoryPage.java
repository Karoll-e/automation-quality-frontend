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
}
