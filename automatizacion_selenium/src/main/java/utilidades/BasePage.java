package utilidades;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {
	
	protected WebDriver driver;
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
	}
	
	protected void esperar(int segundos) {
		try {
			Thread.sleep(segundos * 1000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
	
	protected void hacerScrollYClick(WebElement elemento) {
		if (elemento.isDisplayed() && elemento.isEnabled()) {
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elemento);
			elemento.click();
		}
	}
	
	protected void ingresarTexto(WebElement elemento, String texto) {
		if (elemento.isDisplayed() && elemento.isEnabled()) {
			elemento.clear();
			elemento.sendKeys(texto);
		}
	}
}

