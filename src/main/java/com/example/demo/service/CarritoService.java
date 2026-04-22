package com.example.demo.service;

import com.example.demo.model.Item;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarritoService {

    private final List<Item> items = new ArrayList<>();

    public void agregarItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("El item no puede ser nulo");
        }
        items.add(item);
    }

    public List<Item> obtenerItems() {
        return new ArrayList<>(items);
    }

    public double calcularTotal() {
        return items.stream()
                .mapToDouble(Item::getSubtotal)
                .sum();
    }

    public double calcularTotalConDescuento() {
        double total = calcularTotal();
        if (total > 100) {
            return total * 0.90;
        }
        return total;
    }

    public int cantidadDeItems() {
        return items.size();
    }

    public void vaciarCarrito() {
        items.clear();
    }
}
