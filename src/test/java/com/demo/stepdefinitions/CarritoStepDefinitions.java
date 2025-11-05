package com.demo.stepdefinitions;

import com.demo.hooks.AbrirNavegador;
import com.demo.questions.CantidadEnCarrito;
import com.demo.questions.ProductoEnCarrito;
import com.demo.tasks.AgregarProductoAlCarrito;
import com.demo.tasks.IrAlCarrito;
import com.demo.tasks.LoginUsuario;
import com.demo.util.Constants;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class CarritoStepDefinitions {

    @Given("el usuario esta autenticado en la aplicacion")
    public void elUsuarioEstaAutenticadoEnLaAplicacion() {
        OnStage.theActorCalled(Constants.ACTOR).attemptsTo(
            AbrirNavegador.abrirUrl(Constants.BASE_URL),
            LoginUsuario.conLasCredenciales("standard_user", "secret_sauce")
        );
    }

    @When("el usuario agrega {string} al carrito")
    public void elUsuarioAgregaProductoAlCarrito(String nombreProducto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
            AgregarProductoAlCarrito.conNombre(nombreProducto)
        );
    }

    @Then("el carrito muestra {int} producto")
    @Then("el carrito muestra {int} productos")
    public void elCarritoMuestraProductos(int cantidad) {
        OnStage.theActorInTheSpotlight().should(
            seeThat("La cantidad en el carrito", CantidadEnCarrito.es(), equalTo(cantidad))
        );
    }

    @And("el producto {string} aparece en el carrito")
    public void elProductoApareceEnElCarrito(String nombreProducto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
            IrAlCarrito.paraVerProductos()
        );
        
        OnStage.theActorInTheSpotlight().should(
            seeThat("El producto " + nombreProducto + " está en el carrito", 
                    ProductoEnCarrito.conNombre(nombreProducto), 
                    equalTo(true))
        );
    }
}
