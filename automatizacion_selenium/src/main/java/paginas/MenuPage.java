package paginas;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilidades.BasePage;

public class MenuPage extends BasePage {
	
	private By botonCerrarSesion = By.xpath("/html/body/div/div/div/div[1]/div[1]/div[1]/div/div[2]/div[1]/nav/a[3]");
	
	public MenuPage(WebDriver driver) {
		super(driver);
	}
	
	public void cerrarSesion() {
		WebElement boton = driver.findElement(botonCerrarSesion);
		boton.click();
		esperar(2);
	}
}

