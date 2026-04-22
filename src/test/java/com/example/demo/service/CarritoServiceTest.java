package com.example.demo.service;

import com.example.demo.model.Item;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarritoServiceTest {

    private CarritoService carritoService;

    @BeforeEach
    void setUp() {
        carritoService = new CarritoService();
    }

    @Test
    @DisplayName("Debe agregar un item correctamente")
    void debeAgregarUnItemCorrectamente() {
        Item item = new Item("Mouse", 50, 2);

        carritoService.agregarItem(item);

        assertEquals(1, carritoService.cantidadDeItems());
    }

    @Test
    @DisplayName("Debe lanzar excepción si el item es nulo")
    void debeLanzarExcepcionSiItemEsNulo() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> carritoService.agregarItem(null)
        );

        assertEquals("El item no puede ser nulo", exception.getMessage());
    }

    @Test
    @DisplayName("Debe calcular el total correctamente")
    void debeCalcularTotalCorrectamente() {
        carritoService.agregarItem(new Item("Teclado", 80, 1));
        carritoService.agregarItem(new Item("Mouse", 20, 2));

        double total = carritoService.calcularTotal();

        assertEquals(120, total);
    }

    @Test
    @DisplayName("Debe aplicar descuento cuando el total supera 100")
    void debeAplicarDescuentoCuandoElTotalSupera100() {
        carritoService.agregarItem(new Item("Monitor", 150, 1));

        double totalConDescuento = carritoService.calcularTotalConDescuento();

        assertEquals(135, totalConDescuento);
    }

    @Test
    @DisplayName("No debe aplicar descuento cuando el total es 100 o menor")
    void noDebeAplicarDescuentoCuandoElTotalEs100OMenor() {
        carritoService.agregarItem(new Item("Audifonos", 100, 1));

        double totalConDescuento = carritoService.calcularTotalConDescuento();

        assertEquals(100, totalConDescuento);
    }

    @Test
    @DisplayName("Debe vaciar el carrito correctamente")
    void debeVaciarElCarritoCorrectamente() {
        carritoService.agregarItem(new Item("Laptop", 300, 1));
        carritoService.agregarItem(new Item("Mouse", 25, 1));

        carritoService.vaciarCarrito();

        assertEquals(0, carritoService.cantidadDeItems());
        assertEquals(0, carritoService.calcularTotal());
    }

    @Test
    @DisplayName("Debe devolver una copia de la lista de items")
    void debeDevolverUnaCopiaDeLaListaDeItems() {
        carritoService.agregarItem(new Item("Laptop", 300, 1));

        var items = carritoService.obtenerItems();
        items.clear();

        assertEquals(1, carritoService.cantidadDeItems());
    }

    @Test
    @DisplayName("Debe calcular subtotal del item correctamente")
    void debeCalcularSubtotalDelItemCorrectamente() {
        Item item = new Item("Tablet", 200, 2);

        assertEquals(400, item.getSubtotal());
    }

    @Test
    @DisplayName("Debe lanzar excepción si el nombre está vacío")
    void debeLanzarExcepcionSiNombreEstaVacio() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Item("", 100, 1)
        );

        assertEquals("El nombre no puede estar vacío", exception.getMessage());
    }

    @Test
    @DisplayName("Debe lanzar excepción si el precio es inválido")
    void debeLanzarExcepcionSiPrecioEsInvalido() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Item("Producto", 0, 1)
        );

        assertEquals("El precio debe ser mayor a 0", exception.getMessage());
    }

    @Test
    @DisplayName("Debe lanzar excepción si la cantidad es inválida")
    void debeLanzarExcepcionSiCantidadEsInvalida() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Item("Producto", 10, 0)
        );

        assertEquals("La cantidad debe ser mayor a 0", exception.getMessage());
    }
}
