package com.practicapruebatecnica.prueba.Repo;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.practicapruebatecnica.prueba.model.Producto;

import reactor.core.publisher.Mono;

/** ACCESO A DATOS */
@Repository
public interface IProducto extends ReactiveCrudRepository<Producto,Long>{

    /** creamos este metodo para validar la duplicidad */
    Mono<Boolean> existsByName(String name);
}
