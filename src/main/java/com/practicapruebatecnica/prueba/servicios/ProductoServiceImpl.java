package com.practicapruebatecnica.prueba.servicios;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.practicapruebatecnica.prueba.Repo.IProducto;
import com.practicapruebatecnica.prueba.exception.ResourceNotFoundException;
import com.practicapruebatecnica.prueba.model.Producto;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
@Service
public class ProductoServiceImpl implements IProductoService{

    private final IProducto iProducto;
    public ProductoServiceImpl(IProducto iProducto){
        this.iProducto = iProducto;
    }
       
    /** MOSTRAR TODOS LOS PRODUCTOS */
    public Flux<Producto> all(){
        return this.iProducto.findAll();
    }

    /** REALIZAR UN FILTRO DEL PRODUCTO POR ID*/

    public Mono<Producto> XId(Long id){
        return this.iProducto.findById(id).
               switchIfEmpty(Mono.error(new ResourceNotFoundException("ERROR, EL PRODUCTO CON EL ID : "+id+" NO EXISTE")));
    }

    /** REGISTRAR UN PRODUCTO */
    public Mono<Producto> Guardar(Mono<Producto> producto){
        return producto.
               flatMap(prod ->{
                   if(prod.getPrice() == null || prod.getPrice()<=0){
                      return Mono.error(new ResourceNotFoundException("El precio debe ser mayor a cero"));
                   }     
                   return iProducto.existsByName(prod.getName()).
                          flatMap(existe ->{
                             if(existe){
                                return Mono.error(new ResourceNotFoundException("El producto "+prod.getName().toUpperCase()+" YA EXISTE"));
                             }
                             return iProducto.save(prod);
                    }) ;
                    
               });

    }

    /** ACTUALIZAR PRODUCTO */
    public Mono<?> update(Long id,Producto producto){
       return  iProducto.findById(id)
                .switchIfEmpty(Mono.error( new ResourceNotFoundException("Error al actualizar, el producto con id : "+id+" no existe")))
                .map(existingProduct -> new Producto(existingProduct.getId(), producto.getName(), producto.getPrice(),producto.getStock()))
                .flatMap(iProducto::save)
                .then(Mono.just(Map.of("message","DATOS DEL PRODUCTO MODIFICADO!!!")));
    }

    /** ELIMINAR PRODUCTO */
    public Mono<?> EliminarProducto(Long id){
        return iProducto.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Error al eliminar, el producto con id : "+id+" no existe")))
                .flatMap(iProducto::delete)
                .then(Mono.just(Map.of("message","PRODUCTO ELIMINADO!!!")));
    }

}
