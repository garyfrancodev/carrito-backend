package com.example.demo.controller;

import com.example.demo.model.Item;
import com.example.demo.service.CarritoService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CarritoController.class)
class CarritoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CarritoService carritoService;

    @Test
    @DisplayName("POST /api/carrito/items debe agregar item correctamente")
    void debeAgregarItemCorrectamente() throws Exception {
        doNothing().when(carritoService).agregarItem(any(Item.class));

        String json = """
                {
                  "nombre": "Mouse",
                  "precio": 50,
                  "cantidad": 2
                }
                """;

        mockMvc.perform(post("/api/carrito/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(content().string("Item agregado correctamente"));
    }

    @Test
    @DisplayName("GET /api/carrito/items debe devolver la lista de items")
    void debeDevolverLaListaDeItems() throws Exception {
        List<Item> items = List.of(
                new Item("Mouse", 50, 2),
                new Item("Teclado", 80, 1)
        );

        when(carritoService.obtenerItems()).thenReturn(items);

        mockMvc.perform(get("/api/carrito/items"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Mouse"))
                .andExpect(jsonPath("$[0].precio").value(50.0))
                .andExpect(jsonPath("$[0].cantidad").value(2))
                .andExpect(jsonPath("$[1].nombre").value("Teclado"))
                .andExpect(jsonPath("$[1].precio").value(80.0))
                .andExpect(jsonPath("$[1].cantidad").value(1));
    }

    @Test
    @DisplayName("GET /api/carrito/total debe devolver el total")
    void debeDevolverElTotal() throws Exception {
        when(carritoService.calcularTotal()).thenReturn(120.0);

        mockMvc.perform(get("/api/carrito/total"))
                .andExpect(status().isOk())
                .andExpect(content().string("120.0"));
    }

    @Test
    @DisplayName("GET /api/carrito/total-descuento debe devolver el total con descuento")
    void debeDevolverElTotalConDescuento() throws Exception {
        when(carritoService.calcularTotalConDescuento()).thenReturn(108.0);

        mockMvc.perform(get("/api/carrito/total-descuento"))
                .andExpect(status().isOk())
                .andExpect(content().string("108.0"));
    }

    @Test
    @DisplayName("DELETE /api/carrito debe vaciar el carrito")
    void debeVaciarElCarrito() throws Exception {
        doNothing().when(carritoService).vaciarCarrito();

        mockMvc.perform(delete("/api/carrito"))
                .andExpect(status().isOk())
                .andExpect(content().string("Carrito vaciado correctamente"));
    }

    @Test
    @DisplayName("POST /api/carrito/items debe fallar si el JSON envía datos inválidos")
    void debeFallarSiElJsonTieneDatosInvalidos() throws Exception {
        String json = """
            {
              "nombre": "",
              "precio": 0,
              "cantidad": 0
            }
            """;

        mockMvc.perform(post("/api/carrito/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensaje").value("El nombre no puede estar vacío"));
    }
}
