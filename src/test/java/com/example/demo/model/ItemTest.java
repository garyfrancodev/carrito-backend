package com.example.demo.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemTest {

    @Test
    @DisplayName("Debe crear un item correctamente")
    void debeCrearUnItemCorrectamente() {
        Item item = new Item("Mouse", 50, 2);

        assertEquals("Mouse", item.getNombre());
        assertEquals(50, item.getPrecio());
        assertEquals(2, item.getCantidad());
    }

    @Test
    @DisplayName("Debe calcular el subtotal correctamente")
    void debeCalcularElSubtotalCorrectamente() {
        Item item = new Item("Teclado", 80, 3);

        assertEquals(240, item.getSubtotal());
    }

    @Test
    @DisplayName("Debe lanzar excepción si el nombre es nulo")
    void debeLanzarExcepcionSiElNombreEsNulo() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Item(null, 100, 1)
        );

        assertEquals("El nombre no puede estar vacío", exception.getMessage());
    }

    @Test
    @DisplayName("Debe lanzar excepción si el nombre está vacío")
    void debeLanzarExcepcionSiElNombreEstaVacio() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Item("", 100, 1)
        );

        assertEquals("El nombre no puede estar vacío", exception.getMessage());
    }

    @Test
    @DisplayName("Debe lanzar excepción si el nombre tiene solo espacios")
    void debeLanzarExcepcionSiElNombreTieneSoloEspacios() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Item("   ", 100, 1)
        );

        assertEquals("El nombre no puede estar vacío", exception.getMessage());
    }

    @Test
    @DisplayName("Debe lanzar excepción si el precio es cero")
    void debeLanzarExcepcionSiElPrecioEsCero() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Item("Producto", 0, 1)
        );

        assertEquals("El precio debe ser mayor a 0", exception.getMessage());
    }

    @Test
    @DisplayName("Debe lanzar excepción si el precio es negativo")
    void debeLanzarExcepcionSiElPrecioEsNegativo() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Item("Producto", -10, 1)
        );

        assertEquals("El precio debe ser mayor a 0", exception.getMessage());
    }

    @Test
    @DisplayName("Debe lanzar excepción si la cantidad es cero")
    void debeLanzarExcepcionSiLaCantidadEsCero() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Item("Producto", 10, 0)
        );

        assertEquals("La cantidad debe ser mayor a 0", exception.getMessage());
    }

    @Test
    @DisplayName("Debe lanzar excepción si la cantidad es negativa")
    void debeLanzarExcepcionSiLaCantidadEsNegativa() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Item("Producto", 10, -2)
        );

        assertEquals("La cantidad debe ser mayor a 0", exception.getMessage());
    }
}
