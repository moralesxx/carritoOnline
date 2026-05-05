/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.miumg.laboratorio_uno.controller;

import com.miumg.laboratorio_uno.model.OrderDetail;
import com.miumg.laboratorio_uno.model.Product;
import com.miumg.laboratorio_uno.repository.ProductRepository;
import com.miumg.laboratorio_uno.service.CarritoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CarritoService carritoService;

    @GetMapping("/agregar/{id}")
    public String agregarAlCarrito(@PathVariable Long id, HttpSession session) {
        Product p = productRepository.findById(id).orElse(null);
        if (p != null) {
            OrderDetail detalle = new OrderDetail();
            detalle.setProduct(p);
            detalle.setQuantity(1);
            detalle.setPrice(p.getPrice());
            carritoService.agregarProducto(detalle);
            
            // Forzamos el guardado en la sesión para que el contador suba
            session.setAttribute("carritoService", carritoService);
        }
        return "redirect:/";
    }

    @GetMapping("/ver")
    public String verCarrito(Model model) {
        model.addAttribute("items", carritoService.getItems());
        model.addAttribute("total", carritoService.calcularTotal());
        return "carrito";
    }
}