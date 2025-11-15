package ActividadSimulacionS10;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import paginas.CarritoPage;
import paginas.CheckoutPage;
import paginas.CompletadoPage;
import paginas.LoginPage;
import paginas.MenuPage;
import paginas.ProductosPage;
import paginas.ResumenCheckoutPage;
import utilidades.ConfiguracionDriver;

public class miPrimeraPruebaMarcoPorras {

    private WebDriver driver;
    private LoginPage loginPage;
    private ProductosPage productosPage;
    private CarritoPage carritoPage;
    private CheckoutPage checkoutPage;
    private ResumenCheckoutPage resumenCheckoutPage;
    private CompletadoPage completadoPage;
    private MenuPage menuPage;
    
    private static final String USUARIO = "standard_user";
    private static final String CONTRASENA = "secret_sauce";
    private static final String TOTAL_ESPERADO = "Total: $49.66";
	
	public static void main(String[] args) {
		miPrimeraPruebaMarcoPorras test = new miPrimeraPruebaMarcoPorras();
		test.configurar();
		test.miPrimeraPrueba();
		test.finalizar();
	}
	
	@Before 
	public void configurar() {
		driver = ConfiguracionDriver.configurarDriver();
		inicializarPageObjects();
	}
	
	private void inicializarPageObjects() {
		loginPage = new LoginPage(driver);
		productosPage = new ProductosPage(driver);
		carritoPage = new CarritoPage(driver);
		checkoutPage = new CheckoutPage(driver);
		resumenCheckoutPage = new ResumenCheckoutPage(driver);
		completadoPage = new CompletadoPage(driver);
		menuPage = new MenuPage(driver);
	}

    @Test
	public void miPrimeraPrueba() {
		loginPage.iniciarSesion(USUARIO, CONTRASENA);
		
		productosPage.agregarMochila();
		productosPage.agregarCamisaNegra();
		productosPage.agregarChaqueta();
		productosPage.removerChaqueta();
		productosPage.cambiarOrdenPorPrecio();
		productosPage.clicEnCarrito();
		
		carritoPage.removerCamisaNegra();
		carritoPage.clicEnContinuarComprando();
		
		productosPage.agregarCamisaRoja();
		productosPage.clicEnCarrito();
		
		carritoPage.clicEnFinalizarCompra();
		
		checkoutPage.llenarDatosFacturacion("Marco", "Porras", "90210");
		checkoutPage.clicEnContinuar();
		
		resumenCheckoutPage.verificarTotalFactura(TOTAL_ESPERADO);
		resumenCheckoutPage.clicEnFinalizar();
		
		completadoPage.clicEnVolverAlInicio();
		
		productosPage.clicEnMenu();
		menuPage.cerrarSesion();
	}
	
	@After
	public void finalizar() {
		if (driver != null) {
			driver.quit();
		}
	}
}
