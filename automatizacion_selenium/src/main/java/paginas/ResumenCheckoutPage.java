package paginas;

import static org.junit.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilidades.BasePage;

public class ResumenCheckoutPage extends BasePage {
	
	private By totalFactura = By.xpath("/html/body/div/div/div/div[2]/div/div[2]/div[8]");
	private By botonFinalizar = By.xpath("/html/body/div/div/div/div[2]/div/div[2]/div[9]/button[2]");
	
	public ResumenCheckoutPage(WebDriver driver) {
		super(driver);
	}
	
	public void verificarTotalFactura(String totalEsperado) {
		WebElement elementoTotal = driver.findElement(totalFactura);
		String textoTotal = elementoTotal.getText();
		System.out.println("Total de la factura: " + textoTotal);
		assertEquals("El total de la factura no coincide con el esperado", totalEsperado, textoTotal);
		esperar(2);
	}
	
	public void clicEnFinalizar() {
		WebElement boton = driver.findElement(botonFinalizar);
		boton.click();
		esperar(2);
	}
}

