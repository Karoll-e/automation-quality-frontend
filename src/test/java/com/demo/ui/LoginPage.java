package com.demo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {
	
    public static final Target CAMPO_USER = Target.the("Campo de nombre de usuario")
            .located(By.id("user-name"));

    public static final Target CAMPO_PASSWORD = Target.the("Campo de contraseña")
            .located(By.id("password"));

    public static final Target BOTON_LOGIN = Target.the("Botón de inicio de sesión")
            .located(By.id("login-button"));
}
