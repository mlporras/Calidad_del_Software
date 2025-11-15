package paginas;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilidades.BasePage;

public class CompletadoPage extends BasePage {
	
	private By botonVolverInicio = By.xpath("/html/body/div/div/div/div[2]/button");
	
	public CompletadoPage(WebDriver driver) {
		super(driver);
	}
	
	public void clicEnVolverAlInicio() {
		WebElement boton = driver.findElement(botonVolverInicio);
		boton.click();
		esperar(2);
	}
}

