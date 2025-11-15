package utilidades;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ConfiguracionDriver {
	
	private static final String URL_BASE = "https://www.saucedemo.com/";
	
	public static WebDriver configurarDriver() {
		ChromeOptions opciones = new ChromeOptions();
		opciones.addArguments("--remote-allow-origins=*");
		opciones.addArguments("--disable-blink-features=AutomationControlled");
		
		Map<String, Object> preferencias = new HashMap<>();
		preferencias.put("credentials_enable_service", false);
		preferencias.put("profile.password_manager_enabled", false);
		preferencias.put("profile.password_manager_leak_detection", false);
		preferencias.put("profile.default_content_setting_values.notifications", 2);
		
		opciones.setExperimentalOption("prefs", preferencias);
		opciones.setExperimentalOption("excludeSwitches", new String[]{"enable-automation", "enable-logging"});
		
		String rutaDriver = obtenerRutaChromeDriver();
		System.setProperty("webdriver.chrome.driver", rutaDriver);
		
		WebDriver driver = new ChromeDriver(opciones);
		driver.manage().window().maximize();
		driver.get(URL_BASE);
		
		return driver;
	}
	
	private static String obtenerRutaChromeDriver() {
		File directorioActual = new File(System.getProperty("user.dir"));
		File archivoDriver = new File(directorioActual, "automatizacion_selenium/src/test/resources/Driver/chromedriver.exe");
		
		if (archivoDriver.exists()) {
			return archivoDriver.getAbsolutePath();
		}
		
		archivoDriver = new File(directorioActual, "src/test/resources/Driver/chromedriver.exe");
		if (archivoDriver.exists()) {
			return archivoDriver.getAbsolutePath();
		}
		
		return "./src/test/resources/Driver/chromedriver.exe";
	}
}

