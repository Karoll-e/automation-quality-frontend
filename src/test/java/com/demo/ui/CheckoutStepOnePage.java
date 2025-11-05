package com.demo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutStepOnePage {
    
    public static final Target CONTENEDOR_CHECKOUT = Target.the("Contenedor de checkout step one")
            .located(By.id("checkout_info_container"));
    
    public static final Target CAMPO_FIRST_NAME = Target.the("Campo First Name")
            .located(By.id("first-name"));
    
    public static final Target CAMPO_LAST_NAME = Target.the("Campo Last Name")
            .located(By.id("last-name"));
    
    public static final Target CAMPO_POSTAL_CODE = Target.the("Campo Postal Code")
            .located(By.id("postal-code"));
    
    public static final Target BOTON_CONTINUE = Target.the("Botón Continue")
            .located(By.id("continue"));
    
    public static final Target BOTON_CANCEL = Target.the("Botón Cancel")
            .located(By.id("cancel"));
    
    public static final Target MENSAJE_ERROR = Target.the("Mensaje de error en checkout")
            .located(By.cssSelector("[data-test='error']"));
}
