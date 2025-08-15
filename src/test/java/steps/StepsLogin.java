package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class StepsLogin {

    private WebDriver driver;

    public StepsLogin(Hooks hooks) {
        this.driver = hooks.getDriver();
    }

    @Given("el usuario está en la página de login")
    public void usuarioEnLogin() {
        driver.get("https://miapp.com/login");
    }

    @When("ingresa {string} y {string}")
    public void ingresarCredenciales(String usuario, String clave) {
        driver.findElement(By.id("username")).sendKeys(usuario);
        driver.findElement(By.id("password")).sendKeys(clave);
        driver.findElement(By.id("loginButton")).click();
    }

    @Then("se muestra la pantalla principal")
    public void verificarPantallaPrincipal() {
        assert driver.getTitle().contains("Dashboard");
    }

    @Then("se muestra un mensaje de error de credenciales inválidas")
    public void verificarErrorCredenciales() {
        assert driver.getPageSource().contains("Credenciales inválidas");
    }
}
