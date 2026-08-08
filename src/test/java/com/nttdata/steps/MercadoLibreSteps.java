package com.nttdata.steps;

import com.nttdata.page.MercadoLibrePage;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.nttdata.core.DriverManager.*;

public class MercadoLibreSteps {

    private WebDriver driver;

    // Constructor
    public MercadoLibreSteps(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Validar la visibilidad del logo/pantalla de bienvenida
     */
    public void validarTituloBienvenida() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(MercadoLibrePage.logoHome));
    }

    /**
     * Buscar un producto en la barra de búsqueda
     * @param producto Nombre del producto a buscar
     */
    public void buscarProducto(String producto) {
        WebElement searchInputElement = driver.findElement(MercadoLibrePage.searchInput);
        searchInputElement.sendKeys(producto);
        searchInputElement.sendKeys(Keys.ENTER);
        esperaImplicita();
    }

    /**
     * Validar que la lista de resultados sea visible
     */
    public void validarListaResultados() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(MercadoLibrePage.resultsContainer));
    }

    /**
     * Obtener el texto del primer resultado de la búsqueda
     * @return String con el título del primer producto
     */
    public String getPrimerTituloResultado() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement primerResultado = wait.until(ExpectedConditions.visibilityOfElementLocated(MercadoLibrePage.firstResultTitle));
        return primerResultado.getText().trim();
    }
}