package com.practicapruebatecnica.prueba.servicios;

import com.practicapruebatecnica.prueba.model.Producto;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


public interface IProductoService {
    
    /** MOSTRAR TODOS LOS PRODUCTOS */
    Flux<Producto> all();

    /** REALIZAR UN FILTRO DEL PRODUCTO POR ID*/

    Mono<Producto> XId(Long id);

    /** REGISTRAR UN PRODUCTO */
    Mono<Producto> Guardar(Mono<Producto> producto);

    /** ACTUALIZAR PRODUCTO */
    Mono<?> update(Long id,Producto producto);

    /** ELIMINAR PRODUCTO */
    Mono<?> EliminarProducto(Long id);

}
