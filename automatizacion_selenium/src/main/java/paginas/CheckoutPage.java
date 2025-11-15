package paginas;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilidades.BasePage;

public class CheckoutPage extends BasePage {
	
	private By campoNombre = By.xpath("/html/body/div/div/div/div[2]/div/form/div[1]/div[1]/input");
	private By campoApellido = By.xpath("/html/body/div/div/div/div[2]/div/form/div[1]/div[2]/input");
	private By campoCodigoPostal = By.xpath("/html/body/div/div/div/div[2]/div/form/div[1]/div[3]/input");
	private By botonContinuar = By.xpath("/html/body/div/div/div/div[2]/div/form/div[2]/input");
	
	public CheckoutPage(WebDriver driver) {
		super(driver);
	}
	
	public void llenarDatosFacturacion(String nombre, String apellido, String codigoPostal) {
		WebElement elementoNombre = driver.findElement(campoNombre);
		WebElement elementoApellido = driver.findElement(campoApellido);
		WebElement elementoCodigoPostal = driver.findElement(campoCodigoPostal);
		
		ingresarTexto(elementoNombre, nombre);
		esperar(1);
		ingresarTexto(elementoApellido, apellido);
		esperar(1);
		ingresarTexto(elementoCodigoPostal, codigoPostal);
		esperar(1);
	}
	
	public void clicEnContinuar() {
		WebElement boton = driver.findElement(botonContinuar);
		boton.click();
		esperar(2);
	}
}

