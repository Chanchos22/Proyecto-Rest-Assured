package com.yesicautomatiza;

// Importamos las librerías necesarias para los tests y para la API de RestAssured
import static org.junit.jupiter.api.Assertions.assertTrue; // Para hacer afirmaciones en los tests
import static io.restassured.RestAssured.*; // Importamos RestAssured
import static org.hamcrest.Matchers.*; // Para usar validaciones específicas de RestAssured

import org.json.JSONObject; // Librería para manejar objetos JSON
import org.junit.jupiter.api.BeforeEach; // Anotación para ejecutar código antes de cada test
import org.junit.jupiter.api.Test; // Anotación para definir cada test
import io.restassured.RestAssured; // Clase principal de RestAssured

public class AppTest {

    // Este método se ejecuta antes de cada test, configurando la URL base para los requests de RestAssured
    @BeforeEach
    public void setUp() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    // Test para obtener todos los usuarios
    @Test
    public void getAllUsers() {
        // Aquí usamos given() para establecer cualquier configuración (vacío en este caso),
        // when() para especificar la operación GET, y then() para validar el código de estado
        given().
        when().
            get("/users").
        then().
            statusCode(200); // Esperamos que el código de estado sea 200 (éxito)

        assertTrue(true); // Esta afirmación es opcional y siempre pasa; aquí solo indica que el test corrió correctamente
    }

    // Test para obtener un usuario específico por su ID
    @Test
    public void getUserById() {
        given().
        when().
            get("/users/1"). // Realiza una solicitud GET al endpoint con ID de usuario 1
        then().
            statusCode(200); // Valida que el código de respuesta sea 200
    }

    // Test para crear un usuario nuevo
    @Test
    public void createUser() {
        // Creamos un objeto JSON para los parámetros del request
        JSONObject requestParams = new JSONObject();
        JSONObject address = new JSONObject();

        // Añadimos valores al objeto JSON que representan el usuario
        requestParams.put("name", "test User");
        requestParams.put("username", "testuser");
        requestParams.put("email", "test@user.com");

        // Creamos otro objeto JSON para la dirección y lo añadimos al usuario
        address.put("street", "Test Street");
        address.put("suite", "Apt. 123");
        address.put("city", "Electri");
        address.put("zipcode", "543216789");

        requestParams.put("address", address); // Agregamos el objeto de dirección a los parámetros de usuario

        // Enviamos una solicitud POST para crear el usuario
        given().log().all() // log().all() registra todos los detalles del request y respuesta
            .header("Content-Type", "application/json"). // Configuramos el tipo de contenido a JSON
            body(requestParams.toString()). // Establecemos el cuerpo del request con los datos en formato JSON
        when().
            post("/users"). // Hacemos la solicitud POST al endpoint /users
        then().
            statusCode(201); // Esperamos un código de estado 201 (creado)
    }
}
 //// se utiliza la terminal para correr la ejecucion es : mvn clean test


