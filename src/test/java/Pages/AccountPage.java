package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // LOCATORS
    private By tituloCuenta = By.cssSelector("[data-test='page-title']");
    private By menuUsuario  = By.cssSelector("[data-test='nav-menu']");
    private By botonLogout  = By.cssSelector("[data-test='nav-sign-out']");

    public AccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Metodos

    // Verificar que la pagina de cuenta es visible (login exitoso)
    public boolean cuentaVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tituloCuenta)).isDisplayed();
    }

    // Abrir el menu del usuario
    public void abrirMenuUsuario() {
        wait.until(ExpectedConditions.elementToBeClickable(menuUsuario)).click();
        System.out.println("Se abrio el menu del usuario");
    }

    // Cerrar sesion
    public void cerrarSesion() {
        abrirMenuUsuario();
        wait.until(ExpectedConditions.elementToBeClickable(botonLogout)).click();
        System.out.println("Se cerro la sesion");
    }
}