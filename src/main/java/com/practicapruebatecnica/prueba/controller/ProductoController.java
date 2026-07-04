package com.practicapruebatecnica.prueba.controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.practicapruebatecnica.prueba.model.Producto;
import com.practicapruebatecnica.prueba.servicios.IProductoService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    /** INYECCION DEPENDENCIA */
    private final IProductoService iProductoService;
    public ProductoController(IProductoService iProductoService){
        this.iProductoService = iProductoService;
    }

    /** OBTENER TODOS LOS PRODUCTOS */
    @GetMapping("/todos")
    public Flux<Producto> ObtenerTodos(){
        return this.iProductoService.all();
    }

    // Obtener el producto por Id
    @GetMapping("/filtro/{id}")
    public Mono<Producto> getById(@PathVariable Long id) {
        return this.iProductoService.XId(id);
    }

    /** CREAR UN NUEVO PRODUCTO */
     @PostMapping("/store")
     public Mono<Producto> GuardarProducto(@RequestBody Mono<Producto> producto) {

         return  this.iProductoService.Guardar(producto);
      }

      // modificar datos del producto
    @PutMapping("/update/{id}")
    public Mono<?> update(@PathVariable Long id, @RequestBody Producto producto) {
        return  this.iProductoService.update(id, producto);
    }

    /// eliminar producto
    @DeleteMapping("/delete/{id}")
    public Mono<?> EliminarProducto(@PathVariable Long id){
         return this.iProductoService.EliminarProducto(id);
    }
}
