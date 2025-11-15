package paginas;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilidades.BasePage;

public class CarritoPage extends BasePage {
	
	private By botonRemoverCamisaNegra = By.xpath("/html/body/div/div/div/div[2]/div/div[1]/div[4]/div[2]/div[2]/button");
	private By botonContinuarComprando = By.xpath("/html/body/div/div/div/div[2]/div/div[2]/button[1]");
	private By botonFinalizarCompra = By.xpath("/html/body/div/div/div/div[2]/div/div[2]/button[2]");
	
	public CarritoPage(WebDriver driver) {
		super(driver);
	}
	
	public void removerCamisaNegra() {
		WebElement boton = driver.findElement(botonRemoverCamisaNegra);
		boton.click();
		esperar(2);
	}
	
	public void clicEnContinuarComprando() {
		WebElement boton = driver.findElement(botonContinuarComprando);
		boton.click();
		esperar(2);
	}
	
	public void clicEnFinalizarCompra() {
		WebElement boton = driver.findElement(botonFinalizarCompra);
		boton.click();
		esperar(2);
	}
}

