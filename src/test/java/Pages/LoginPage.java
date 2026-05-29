package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // LOCATORS
    private By campoEmail      = By.cssSelector("[data-test='email']");
    private By campoPassword   = By.cssSelector("[data-test='password']");
    private By botonLogin      = By.cssSelector("[data-test='login-submit']");
    private By mensajeError    = By.cssSelector("[data-test='login-error']");
    public  By tituloLogin     = By.xpath("//h3[contains(text(),'Login')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Metodos

    // Ingresar texto
    public void ingresarEmail(String email) {
        WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(campoEmail));
        campo.clear();
        campo.sendKeys(email);
        System.out.println("Se ingreso el email");
    }

    public void ingresarPassword(String password) {
        WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(campoPassword));
        campo.clear();
        campo.sendKeys(password);
        System.out.println("Se ingreso el password");
    }

    // Click boton login
    public void clickBotonLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(botonLogin)).click();
        System.out.println("Se hizo click en login");
    }

    // Hacer login completo
    public void hacerLogin(String email, String password) {
        ingresarEmail(email);
        ingresarPassword(password);
        clickBotonLogin();
    }

    // Verificar que la pagina de login es visible
    public boolean visibleLoginPage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(campoEmail)).isDisplayed();
    }

    // Verificar mensaje de error visible
    public boolean errorVisibleLogin() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeError)).isDisplayed();
    }

    // Obtener texto del mensaje de error
    public String obtenerTextoError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeError)).getText();
    }
}