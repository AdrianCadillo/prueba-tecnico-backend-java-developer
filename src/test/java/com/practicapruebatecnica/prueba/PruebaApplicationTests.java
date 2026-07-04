package com.practicapruebatecnica.prueba;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.web.reactive.server.WebTestClient;

import com.practicapruebatecnica.prueba.model.Producto;

@SpringBootTest
class PruebaApplicationTests {

	@Autowired
    private ApplicationContext context;
	private WebTestClient cliente;
 

	@BeforeEach
	void setup() {
		cliente = WebTestClient.bindToApplicationContext(context).build();
	}
	/** realizamos las pruebas */

	/// consultar productos
	@Test
	void testMostrarProductos() {

		cliente.get()
				.uri("/api/productos/todos")
				.exchange()
				.expectStatus().isOk()
				.expectBody();
				 
	}

	/// crear producto
	 @Test
    void testCrearProducto() {

        Producto p = new Producto(null, "Laptop", 1500.00, 10);

        cliente.post()
                .uri("/api/productos/store")
                .bodyValue(p)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.name").isEqualTo("Laptop");
    }

	 
	/// actualizar producto
	@Test
	void testModificarProducto() {

		Map<String,Object> producto = new HashMap<>();

		producto.put("name", "nuevo producto");
		producto.put("price", 12);
		producto.put("stock", 23);
		cliente.put()
				.uri("/api/productos/update/1")
				.bodyValue(producto)
				.exchange()
				.expectStatus().isOk();
	}
	
}
