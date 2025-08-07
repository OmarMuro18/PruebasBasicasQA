package com.omarmuro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PruebasFacebook
{
    public static void main(String[] arg)
    {   //creamos una instancia de chromeDriver para abrir el navegador
        WebDriver driver = new ChromeDriver();

        //navegamos hasta la pagina de Facebook
        driver.get("https://www.facebook.com");

        //Guardamos en unas variables el titulo esperado y el titulo que nos dara la pagina
        String expectedTitle = "Facebook - Inicia sesión o regístrate";
        String actualTitle = driver.getTitle();;

        //Comprobamos que el titulo de la pagina se igual al esperado
        if(actualTitle.equals(expectedTitle)) {
            System.out.println("Titulo Correcto");
        } else {
            System.out.println("Titulo Incorrecto");
            System.out.println((driver.getTitle()));
        }

        //Cerramos el navegador
        driver.quit();
    }
}
