package com.demo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutStepTwoPage {
    
    public static final Target CONTENEDOR_RESUMEN = Target.the("Contenedor del resumen de checkout")
            .located(By.id("checkout_summary_container"));
    
    public static final Target LISTA_ITEMS = Target.the("Lista de items en el resumen")
            .located(By.className("cart_list"));
    
    public static final Target ITEMS_CARRITO = Target.the("Items del carrito en resumen")
            .located(By.className("cart_item"));
    
    public static final Target INFORMACION_PAGO = Target.the("Información de pago")
            .located(By.className("summary_info"));
    
    public static final Target SUBTOTAL = Target.the("Subtotal de la compra")
            .located(By.className("summary_subtotal_label"));
    
    public static final Target TAX = Target.the("Impuesto de la compra")
            .located(By.className("summary_tax_label"));
    
    public static final Target TOTAL = Target.the("Total de la compra")
            .located(By.className("summary_total_label"));
    
    public static final Target BOTON_FINISH = Target.the("Botón Finish")
            .located(By.id("finish"));
    
    public static final Target BOTON_CANCEL = Target.the("Botón Cancel")
            .located(By.id("cancel"));
    
    // Target dinámico para verificar producto específico en el resumen
    public static Target ITEM_POR_NOMBRE(String nombreProducto) {
        return Target.the("Item " + nombreProducto + " en el resumen")
                .locatedBy("//div[@class='cart_item']//div[@class='inventory_item_name' and text()='{0}']")
                .of(nombreProducto);
    }
}
