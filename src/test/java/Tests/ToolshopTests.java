package Tests;

import Base.Base;
import Pages.AccountPage;
import Pages.CartPage;
import Pages.ContactPage;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.ProductPage;
import Pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ToolshopTests extends Base {

    private static final String EMAIL_VALIDO = "customer@practicesoftwaretesting.com";
    private static final String PASS_VALIDO  = "welcome01";

    // ============================================================
    // MODULO: CATALOGO Y BUSQUEDA
    // ============================================================

    @Test
    public void TC01_catalogoCargaProductos() {
        System.out.println("Iniciando TC01 - Carga del catalogo");
        navigateTo(URL_BASE);
        HomePage home = new HomePage(driver);

        Assert.assertTrue(home.catalogoVisible(), "El catalogo no mostro productos");
        Assert.assertTrue(home.contarProductos() > 0, "No hay productos en el catalogo");
        System.out.println("PASO TC01");
    }

    @Test
    public void TC02_busquedaConResultados() {
        System.out.println("Iniciando TC02 - Busqueda con resultados");
        navigateTo(URL_BASE);
        HomePage home = new HomePage(driver);

        home.buscarProducto("Hammer");

        Assert.assertTrue(home.contarProductos() > 0, "La busqueda no devolvio resultados");
        System.out.println("PASO TC02");
    }

    @Test
    public void TC03_busquedaSinResultados() {
        System.out.println("Iniciando TC03 - Busqueda sin resultados");
        navigateTo(URL_BASE);
        HomePage home = new HomePage(driver);

        // El sitio filtra visualmente pero mantiene elementos en DOM;
        // se valida por el mensaje de "no results" o por conteo real
        home.buscarProducto("zzzzzzzz");

        Assert.assertTrue(home.sinResultadosVisible(), "Se esperaba mensaje o conteo cero de resultados");
        System.out.println("PASO TC03");
    }

    @Test
    public void TC04_resetDeBusqueda() {
        System.out.println("Iniciando TC04 - Reset de busqueda");
        navigateTo(URL_BASE);
        HomePage home = new HomePage(driver);

        home.buscarProducto("Hammer");
        home.clickReset();

        Assert.assertTrue(home.contarProductos() > 1, "El reset no restauro el catalogo");
        System.out.println("PASO TC04");
    }

    @Test
    public void TC05_navegarAHandTools() {
        System.out.println("Iniciando TC05 - Navegacion a Hand Tools");
        navigateTo(URL_BASE);
        HomePage home = new HomePage(driver);

        // Navegamos por URL directa porque el nav de categorias no expone data-test clickeable
        home.irAHandTools();

        Assert.assertTrue(home.contarProductos() > 0, "No se cargaron productos de Hand Tools");
        System.out.println("PASO TC05");
    }

    @Test
    public void TC06_ordenarVisible() {
        System.out.println("Iniciando TC06 - Menu de ordenar visible");
        navigateTo(URL_BASE);
        HomePage home = new HomePage(driver);

        Assert.assertTrue(home.ordenarVisible(), "El menu de ordenar no es visible");
        System.out.println("PASO TC06");
    }

    // ============================================================
    // MODULO: DETALLE DE PRODUCTO Y CARRITO
    // ============================================================

    @Test
    public void TC07_abrirDetalleProducto() {
        System.out.println("Iniciando TC07 - Abrir detalle de producto");
        navigateTo(URL_BASE);
        HomePage home = new HomePage(driver);
        ProductPage producto = new ProductPage(driver);

        home.abrirPrimerProducto();

        Assert.assertTrue(producto.detalleVisible(), "No se abrio el detalle del producto");
        Assert.assertFalse(producto.obtenerPrecio().isEmpty(), "El producto no muestra precio");
        System.out.println("PASO TC07");
    }

    @Test
    public void TC08_agregarProductoAlCarrito() {
        System.out.println("Iniciando TC08 - Agregar producto al carrito");
        navigateTo(URL_BASE);
        HomePage home = new HomePage(driver);
        ProductPage producto = new ProductPage(driver);

        home.abrirPrimerProducto();
        producto.agregarAlCarrito();

        Assert.assertTrue(producto.carritoTiene("1"), "El carrito no muestra 1 producto");
        System.out.println("PASO TC08");
    }

    @Test
    public void TC09_agregarVariasUnidades() {
        System.out.println("Iniciando TC09 - Agregar varias unidades");
        navigateTo(URL_BASE);
        HomePage home = new HomePage(driver);
        ProductPage producto = new ProductPage(driver);

        home.abrirPrimerProducto();
        producto.aumentarCantidad();
        producto.agregarAlCarrito();

        Assert.assertTrue(producto.carritoTiene("2"), "El carrito no muestra 2 unidades");
        System.out.println("PASO TC09");
    }

    @Test
    public void TC10_verProductoEnCarrito() {
        System.out.println("Iniciando TC10 - Ver producto en el carrito");
        navigateTo(URL_BASE);
        HomePage home = new HomePage(driver);
        ProductPage producto = new ProductPage(driver);
        CartPage carrito = new CartPage(driver);

        home.abrirPrimerProducto();
        producto.agregarAlCarrito();
        carrito.abrirCarrito();

        // Validar por URL en lugar de un data-test que no existe
        Assert.assertTrue(carrito.carritoVisible(), "No se navego a la pagina del carrito");
        Assert.assertTrue(carrito.contarItems() > 0, "El carrito no tiene items");
        System.out.println("PASO TC10");
    }

    @Test
    public void TC11_eliminarProductoDelCarrito() {
        System.out.println("Iniciando TC11 - Eliminar producto del carrito");
        navigateTo(URL_BASE);
        HomePage home = new HomePage(driver);
        ProductPage producto = new ProductPage(driver);
        CartPage carrito = new CartPage(driver);

        home.abrirPrimerProducto();
        producto.agregarAlCarrito();
        carrito.abrirCarrito();

        int itemsAntes = carrito.contarItems();
        carrito.eliminarPrimerProducto();
        int itemsDespues = carrito.contarItems();

        Assert.assertTrue(itemsDespues < itemsAntes, "El producto no se elimino del carrito");
        System.out.println("PASO TC11");
    }

    // ============================================================
    // MODULO: LOGIN
    // ============================================================

    @Test
    public void TC12_loginExitoso() {
        System.out.println("Iniciando TC12 - Login exitoso");
        navigateTo(URL_BASE + "/auth/login");
        LoginPage login = new LoginPage(driver);
        AccountPage cuenta = new AccountPage(driver);

        login.hacerLogin(EMAIL_VALIDO, PASS_VALIDO);

        Assert.assertTrue(cuenta.cuentaVisible(), "No se entro a la cuenta del usuario");
        System.out.println("PASO TC12");
    }

    @Test
    public void TC13_loginCredencialesInvalidas() {
        System.out.println("Iniciando TC13 - Login con credenciales invalidas");
        navigateTo(URL_BASE + "/auth/login");
        LoginPage login = new LoginPage(driver);

        login.hacerLogin("noexiste@correo.com", "claveMala123");

        Assert.assertTrue(login.errorVisibleLogin(), "No se mostro el mensaje de error");
        System.out.println("PASO TC13");
    }

    @Test
    public void TC14_loginCamposVacios() {
        System.out.println("Iniciando TC14 - Login con campos vacios");
        navigateTo(URL_BASE + "/auth/login");
        LoginPage login = new LoginPage(driver);

        login.clickBotonLogin();

        Assert.assertTrue(login.visibleLoginPage(), "El login deberia seguir visible sin datos");
        System.out.println("PASO TC14");
    }

    @Test
    public void TC15_logout() {
        System.out.println("Iniciando TC15 - Logout");
        navigateTo(URL_BASE + "/auth/login");
        LoginPage login = new LoginPage(driver);
        AccountPage cuenta = new AccountPage(driver);

        login.hacerLogin(EMAIL_VALIDO, PASS_VALIDO);
        Assert.assertTrue(cuenta.cuentaVisible(), "No se entro a la cuenta antes del logout");

        cuenta.cerrarSesion();

        Assert.assertTrue(login.visibleLoginPage(), "No se cerro la sesion correctamente");
        System.out.println("PASO TC15");
    }

    // ============================================================
    // MODULO: REGISTRO
    // ============================================================

    @Test
    public void TC16_registroVisible() {
        System.out.println("Iniciando TC16 - Pagina de registro visible");
        navigateTo(URL_BASE + "/auth/register");
        RegisterPage registro = new RegisterPage(driver);

        Assert.assertTrue(registro.registroVisible(), "No se cargo la pagina de registro");
        System.out.println("PASO TC16");
    }

    @Test
    public void TC17_registroCamposVacios() {
        System.out.println("Iniciando TC17 - Registro con campos vacios (validacion)");
        navigateTo(URL_BASE + "/auth/register");
        RegisterPage registro = new RegisterPage(driver);

        registro.clickRegistrar();

        Assert.assertTrue(registro.errorVisible(), "No se mostraron validaciones de campos obligatorios");
        System.out.println("PASO TC17");
    }

    // ============================================================
    // MODULO: CONTACTO
    // ============================================================

    @Test
    public void TC18_contactoVisible() {
        System.out.println("Iniciando TC18 - Pagina de contacto visible");
        navigateTo(URL_BASE + "/contact");
        ContactPage contacto = new ContactPage(driver);

        Assert.assertTrue(contacto.contactoVisible(), "No se cargo el formulario de contacto");
        System.out.println("PASO TC18");
    }

    @Test
    public void TC19_contactoCamposVacios() {
        System.out.println("Iniciando TC19 - Contacto con campos vacios (validacion)");
        navigateTo(URL_BASE + "/contact");
        ContactPage contacto = new ContactPage(driver);

        contacto.clickEnviar();

        Assert.assertTrue(contacto.errorVisible(), "No se mostraron validaciones en contacto");
        System.out.println("PASO TC19");
    }

    @Test
    public void TC20_contactoEnvioCorrecto() {
        System.out.println("Iniciando TC20 - Contacto con datos correctos");
        navigateTo(URL_BASE + "/contact");
        ContactPage contacto = new ContactPage(driver);

        contacto.llenarFormulario(
                "Jose",
                "Velazquez",
                "jose.prueba@correo.com",
                "Customer service",
                "Este es un mensaje de prueba automatizado para validar el formulario de contacto."
        );
        contacto.clickEnviar();

        Assert.assertTrue(contacto.exitoVisible(), "No se mostro el mensaje de exito en contacto");
        System.out.println("PASO TC20");
    }
}