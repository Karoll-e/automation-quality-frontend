package com.demo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutCompletePage {
    
    public static final Target CONTENEDOR_COMPLETE = Target.the("Contenedor de checkout complete")
            .located(By.id("checkout_complete_container"));
    
    public static final Target TITULO_COMPLETO = Target.the("Título de orden completada")
            .located(By.className("complete-header"));
    
    public static final Target MENSAJE_CONFIRMACION = Target.the("Mensaje de confirmación de la orden")
            .located(By.className("complete-text"));
    
    public static final Target IMAGEN_PONY = Target.the("Imagen de confirmación")
            .located(By.className("pony_express"));
    
    public static final Target BOTON_BACK_HOME = Target.the("Botón Back Home")
            .located(By.id("back-to-products"));
}
