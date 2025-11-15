package paginas;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilidades.BasePage;

public class LoginPage extends BasePage {
	
	private By campoUsuario = By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[1]/input");
	private By campoContrasena = By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[2]/input");
	private By botonIniciarSesion = By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/input");
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	public void iniciarSesion(String usuario, String contrasena) {
		WebElement elementoUsuario = driver.findElement(campoUsuario);
		WebElement elementoContrasena = driver.findElement(campoContrasena);
		WebElement elementoBoton = driver.findElement(botonIniciarSesion);
		
		ingresarTexto(elementoUsuario, usuario);
		ingresarTexto(elementoContrasena, contrasena);
		hacerScrollYClick(elementoBoton);
		esperar(2);
	}
}

