package com.omarmuro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PruebaGoogle {
    public static void main(String[] args){
        //Creamos instancia de chromeDriver para abrir el navegador chrome
        WebDriver driver = new ChromeDriver();

        //Navegamos a la pagina principal de Google
        driver.get("https://www.google.com");

        //Buscamos la caja de texto para ingresar busqueda por el atributo name
        WebElement searchBox = driver.findElement(By.name("q"));

        //Escribimos el texto "Quality Assurance en la caja de busqueda"
        searchBox.sendKeys("Quality Assurance");

        //Enviara la busqueda
        searchBox.submit();

        //Imprimimos en consola el titulo de la pagina resultante
        System.out.println("Titulo de la pagina:" + driver.getTitle());

        //Cerrar ek navegador y finalizar sesion
        driver.quit();
    }
}
