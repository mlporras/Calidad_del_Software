package paginas;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utilidades.BasePage;

public class ProductosPage extends BasePage {
	
	private By botonAgregarMochila = By.xpath("/html/body/div/div/div/div[2]/div/div/div/div[1]/div[2]/div[2]/button");
	private By botonAgregarCamisaNegra = By.xpath("/html/body/div/div/div/div[2]/div/div/div/div[3]/div[2]/div[2]/button");
	private By botonAgregarChaqueta = By.xpath("/html/body/div/div/div/div[2]/div/div/div/div[4]/div[2]/div[2]/button");
	private By botonRemoverChaqueta = By.xpath("/html/body/div/div/div/div[2]/div/div/div/div[4]/div[2]/div[2]/button");
	private By selectorOrden = By.xpath("/html/body/div/div/div/div[1]/div[2]/div/span/select");
	private By botonCarrito = By.xpath("/html/body/div/div/div/div[1]/div[1]/div[3]/a");
	private By botonAgregarCamisaRoja = By.xpath("/html/body/div/div/div/div[2]/div/div/div/div[6]/div[2]/div[2]/button");
	private By botonMenu = By.xpath("/html/body/div/div/div/div[1]/div[1]/div[1]/div/div[1]/div/button");
	
	public ProductosPage(WebDriver driver) {
		super(driver);
	}
	
	public void agregarMochila() {
		WebElement boton = driver.findElement(botonAgregarMochila);
		boton.click();
		esperar(2);
	}
	
	public void agregarCamisaNegra() {
		WebElement boton = driver.findElement(botonAgregarCamisaNegra);
		boton.click();
		esperar(2);
	}
	
	public void agregarChaqueta() {
		WebElement boton = driver.findElement(botonAgregarChaqueta);
		boton.click();
		esperar(2);
	}
	
	public void removerChaqueta() {
		WebElement boton = driver.findElement(botonRemoverChaqueta);
		boton.click();
		esperar(2);
	}
	
	public void cambiarOrdenPorPrecio() {
		WebElement selector = driver.findElement(selectorOrden);
		Select select = new Select(selector);
		select.selectByValue("hilo");
		esperar(2);
	}
	
	public void clicEnCarrito() {
		WebElement boton = driver.findElement(botonCarrito);
		boton.click();
		esperar(2);
	}
	
	public void agregarCamisaRoja() {
		WebElement boton = driver.findElement(botonAgregarCamisaRoja);
		boton.click();
		esperar(2);
	}
	
	public void clicEnMenu() {
		WebElement boton = driver.findElement(botonMenu);
		boton.click();
		esperar(2);
	}
}

