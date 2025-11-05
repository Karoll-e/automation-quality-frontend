package com.demo.stepdefinitions;

import com.demo.questions.*;
import com.demo.tasks.*;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class CheckoutStepDefinitions {

    @Given("el usuario tiene productos en el carrito")
    public void elUsuarioTieneProductosEnElCarrito() {
        // Agregar un producto por defecto al carrito
        OnStage.theActorInTheSpotlight().attemptsTo(
            AgregarProductoAlCarrito.conNombre("Sauce Labs Backpack")
        );
    }

    @When("el usuario procede al checkout desde el carrito")
    public void elUsuarioProcedeAlCheckoutDesdeElCarrito() {
        OnStage.theActorInTheSpotlight().attemptsTo(
            IrAlCarrito.paraVerProductos(),
            IrAlCheckout.desdeElCarrito()
        );
    }

    @And("el usuario completa la informacion personal:")
    public void elUsuarioCompletaLaInformacionPersonal(DataTable dataTable) {
        List<Map<String, String>> datos = dataTable.asMaps(String.class, String.class);
        Map<String, String> primerRegistro = datos.get(0);
        
        String firstName = primerRegistro.get("firstName");
        String lastName = primerRegistro.get("lastName");
        String postalCode = primerRegistro.get("postalCode");
        
        OnStage.theActorInTheSpotlight().attemptsTo(
            CompletarInformacionCheckout.conDatos(firstName, lastName, postalCode)
        );
    }

    @And("el usuario continua al resumen de compra")
    public void elUsuarioContinuaAlResumenDeCompra() {
        // Este paso está implícito en CompletarInformacionCheckout
        // Solo verificamos que estamos en la página correcta
        OnStage.theActorInTheSpotlight().should(
            seeThat("El resumen de checkout es visible", ResumenCheckout.esVisible(), equalTo(true))
        );
    }

    @Then("el usuario visualiza el resumen con los productos agregados")
    public void elUsuarioVisualizaElResumenConLosProductosAgregados() {
        OnStage.theActorInTheSpotlight().should(
            seeThat("El resumen de checkout está visible", ResumenCheckout.esVisible(), equalTo(true))
        );
    }

    @And("el usuario visualiza el total de la compra")
    public void elUsuarioVisualizaElTotalDeLaCompra() {
        OnStage.theActorInTheSpotlight().should(
            seeThat("El total de la compra", TotalCompra.esVisible(), not(emptyString()))
        );
    }

    @When("el usuario finaliza la compra")
    public void elUsuarioFinalizaLaCompra() {
        OnStage.theActorInTheSpotlight().attemptsTo(
            FinalizarCompra.ahora()
        );
    }

    @Then("el usuario visualiza el mensaje {string}")
    public void elUsuarioVisualizaElMensaje(String mensajeEsperado) {
        OnStage.theActorInTheSpotlight().should(
            seeThat("El mensaje de confirmación", 
                    MensajeConfirmacion.delTitulo(), 
                    containsString(mensajeEsperado))
        );
    }

    @And("el usuario visualiza la confirmacion {string}")
    public void elUsuarioVisualizaLaConfirmacion(String confirmacionEsperada) {
        OnStage.theActorInTheSpotlight().should(
            seeThat("La confirmación", 
                    MensajeConfirmacion.deDescripcion(), 
                    containsString(confirmacionEsperada))
        );
    }

    @And("el usuario intenta continuar sin llenar datos")
    public void elUsuarioIntentaContinuarSinLlenarDatos() {
        OnStage.theActorInTheSpotlight().attemptsTo(
            IntentarContinuarSinDatos.enCheckout()
        );
    }

    @Then("el usuario visualiza el error {string}")
    public void elUsuarioVisualizaElError(String errorEsperado) {
        OnStage.theActorInTheSpotlight().should(
            seeThat("El mensaje de error", 
                    MensajeError.enCheckout(), 
                    containsString(errorEsperado))
        );
    }
}
