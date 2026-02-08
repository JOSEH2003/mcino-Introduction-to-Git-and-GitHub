package com.pruebaaws.prueba.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.pruebaaws.prueba.entity.Carrito;
import com.pruebaaws.prueba.entity.Producto;
import com.pruebaaws.prueba.entity.Usuario;
import com.pruebaaws.prueba.repository.CarritoRepository;
import com.pruebaaws.prueba.repository.ProductoRepository;
import com.pruebaaws.prueba.repository.UsuarioRepository;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

    private final CarritoRepository carritoRepo;
    private final ProductoRepository productoRepo;
    private final UsuarioRepository usuarioRepo;

    // ✅ Inyección por constructor (RECOMENDADO)
    public CarritoController(
            CarritoRepository carritoRepo,
            ProductoRepository productoRepo,
            UsuarioRepository usuarioRepo
    ) {
        this.carritoRepo = carritoRepo;
        this.productoRepo = productoRepo;
        this.usuarioRepo = usuarioRepo;
    }

    @PostMapping("/agregar")
    public String agregarAlCarrito(
            @RequestParam Long productoId,
            @RequestParam Long usuarioId
    ) {

        // 1️⃣ Buscar producto
        Producto producto = productoRepo.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        // 2️⃣ Buscar usuario
        Usuario usuario = usuarioRepo.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // 3️⃣ Crear carrito
        Carrito carrito = new Carrito();
        carrito.setProducto(producto);
        carrito.setUsuario(usuario);
        carrito.setCantidad(1);

        // 4️⃣ Guardar carrito
        carritoRepo.save(carrito);

        return "redirect:/productos";
    }
}


