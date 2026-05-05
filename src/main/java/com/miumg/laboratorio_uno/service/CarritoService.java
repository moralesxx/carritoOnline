/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.miumg.laboratorio_uno.service;

import com.miumg.laboratorio_uno.model.OrderDetail;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;
import java.util.ArrayList;
import java.util.List;

@Service
@SessionScope // Carrito único para cada usuario que va a entrar.
public class CarritoService {

    private List<OrderDetail> items = new ArrayList<>();

    public void agregarProducto(OrderDetail detalle) {
        items.add(detalle);
    }

    public List<OrderDetail> getItems() {
        return items;
    }

    public double calcularTotal() {
        return items.stream().mapToDouble(i -> i.getPrice() * i.getQuantity()).sum();
    }

    public void limpiarCarrito() {
        items.clear();
    }
}