package steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.*;

public class LoginSteps {

    private final WebDriver driver;

    public LoginSteps(GlobalSteps global) {
        this.driver = global.driver;
    }


    @Given("Se navega a la pagina {string}")
    public void navegarPagina(String url) {
        driver.get(url);
    }

    @When("Se completa el formulario con el username {string} y el password {string}")
    public void completarFormulario(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.className("radius")).click();
    }

    @Then("Se verifica que el mensaje de error es {string}")
    public void validarqueMuestreMensaje(String mensaje) {
        final var alert = driver.findElement(By.cssSelector("#flash-messages #flash"));

        assertAll(
                () -> alert.isDisplayed(),
                () -> assertTrue(alert.getText().trim().contains(mensaje))
        );

    }
}
