package com.nttdata.runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {
                "html:target/cucumber/cucumber-report.html",
                "json:target/cucumber/cucumber.json"
        },
        stepNotifications = true,
        features = "src/test/resources/features",
        glue = "com.nttdata",
       /* tags = "@test"*/   /**Prueba en Clase*/
       /* tags = "@busquedaProducto" */ /**MPagina  Mercado Libre Pruebas */

        //tags = "@Test01_Login" /*Mi test 001-Iniciar Sesión  y Valida Autenticacion*/
        tags = "@Test02_Navegacion"

)
public class RunnerTest {
}
