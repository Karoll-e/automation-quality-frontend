package com.demo.stepdefinitions;

import com.demo.hooks.AbrirNavegador;
import com.demo.questions.CatalogoDeProductos;
import com.demo.tasks.LoginUsuario;
import com.demo.util.Constants;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class RegistroStepDefinitions {

    private String usuarioTemporal;
    private String contrasenaTemporal;

    @Given("el usuario se encuentra en la pagina de inicio de sesion de Sauce Demo")
    public void elUsuarioSeEncuentraEnLaPaginaDeInicioDeSesionDeSauceDemo() {
        OnStage.theActorCalled(Constants.ACTOR).attemptsTo(
            AbrirNavegador.abrirUrl(Constants.BASE_URL)
        );
    }

    @When("el usuario ingresa {string} como nombre de usuario")
    public void elUsuarioIngresaComoNombreDeUsuario(String usuario) {
        this.usuarioTemporal = usuario;
    }

    @And("el usuario ingresa {string} como contrasena")
    public void elUsuarioIngresaComoContrasena(String contrasena) {
        this.contrasenaTemporal = contrasena;
    }

    @And("el usuario confirma el inicio de sesion")
    public void elUsuarioConfirmaElInicioDeSesion() {
        OnStage.theActorCalled(Constants.ACTOR).attemptsTo(
            LoginUsuario.conLasCredenciales(usuarioTemporal, contrasenaTemporal)
        );
    }

    @Then("el usuario visualiza el catalogo completo de productos disponibles para compra")
    public void elUsuarioVisualizaElCatalogoCompletoDeProductosDisponiblesParaCompra() {
        OnStage.theActorInTheSpotlight().should(
            seeThat(CatalogoDeProductos.esVisible(), equalTo(true))
        );
    }
}

