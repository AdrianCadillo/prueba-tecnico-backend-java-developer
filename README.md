Microservicio para gestión de productos 

○ Instrucciones para compilar y ejecutar mediante Docker.

- REQUISITOS

Tener Docker desktop instalado y java jdk 17 o superior.

- PASOS PARA CORRER EL PROYECTO

✅ clonar el proyecto
✅ clonar el proyecto (git clone <URL_DEL_REPOSITORIO>)
✅ Entrar al proyecto
✅ mvn clean verify (generar el target)
✅ construir la imagen (docker compose build)
✅ ejecutar la aplicacion (docker compose up)
✅ se creara un sevidor en el puerto 8080
ejemplo : http://localhost:8080/


○ Instrucciones para ejecutar los tests y generar el reporte de cobertura.

- ejecutar mvn clean test   | mvnw clean test

○ Ejemplos de consumo de los endpoints (cURL o colección de Postman).

✅El proyecto trata para hacer un crud de productos , tiene 5 endpoints
 
  👉 PARA CONSULTAR TODOS LOS PRODUCTOS EXISTENTES  (USANDO POSTMAN O CUALQUIER NAVEGADOR)

    http://localhost:8080/api/productos/todos   (method GET)
  
  👉 PARA CREAR UN NUEVO PRODUCTO (USANDO POSTMAN) => ESTE PROCESO VALIDA LA DUPLICIDAD DE DATOS
    
    http://localhost:8080/api/productos/store   (method POST)

    Esta endpoint para crear un nuevo producto, recibe un body tipo json
    ejemplo : 
    {
     "name":"Producto Nombre",
     "price":38,
     "stock":12
    }
   
   👉 PARA MODIFICAR EL PRODUCTO (USANDO POSTMAN)

    http://localhost:8080/api/productos/update/1     (method PUT)

    Esta endpoint para poder actualizar el producto, recibe un body tipo json, ademas en 
    la url "http://localhost:8080/api/productos/update/1" , indicamos ese valor "1", para 
    poder inidicar el id del producto que deseamos modificar.

    ejemplo : lo que debe ir en el body tipo json

    {
      "name":"Aji de gallina",
      "price":10,
      "stock":300
    }

   👉 PARA ELIMINAR UN PRODUCTO  (USANDO POSTMAN)

      http://localhost:8080/api/productos/delete/1      (method DELETE)

      Esta endpoint, permite eliminar un producto, indicando el id desde la url
      "http://localhost:8080/api/productos/delete/1", por ejemplo ese 1 que indique en 
      la url , indica que voy eliminar un producto con id : 1

   👉 BUSCAR UN PRODUCTO POR ID  (USANDO POSTMAN O NAVEGADOR)
    
     http://localhost:8080/api/productos/filtro/1

     Esta endpoint , permite buscar un producto en especifico por el id,
     por ejemplo , esta url : "http://localhost:8080/api/productos/filtro/1",
     indica que vamos a filtrar un producto por el id= 1, donde ese id lo pasamos por la 
     url









