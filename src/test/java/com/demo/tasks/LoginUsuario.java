package com.demo.tasks;

import com.demo.ui.InventoryPage;
import com.demo.ui.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginUsuario implements Task {
    
    private final String nombreUsuario;
    private final String contrasena;
    
    public LoginUsuario(String nombreUsuario, String contrasena) {
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
    }
    
    public static LoginUsuario conLasCredenciales(String nombreUsuario, String contrasena) {
        return new LoginUsuario(nombreUsuario, contrasena);
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            WaitUntil.the(LoginPage.CAMPO_USER, isVisible()).forNoMoreThan(10).seconds(),
            Enter.theValue(nombreUsuario).into(LoginPage.CAMPO_USER),
            Enter.theValue(contrasena).into(LoginPage.CAMPO_PASSWORD),
            Click.on(LoginPage.BOTON_LOGIN),
            WaitUntil.the(InventoryPage.CONTENEDOR_INVENTARIO, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
