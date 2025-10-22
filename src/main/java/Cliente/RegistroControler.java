/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Cliente;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.ArrayList;

/**
 *
 * @author saimo
 */
public class RegistroControler {
    
    private final Gson gson = new Gson();
    //1.Crear un cliente HTTPClient.
    private final HttpClient cliente = HttpClient.newHttpClient();
    private final String ApiUrl = "http://localhost/ApiProducto/ApiRegistro.php";
    

    public ArrayList<Registro> obtenerRegistros() {
        //2.Crear la petición deseada (GET, POST, PUT, DELETE, etc)con la clase HTTPRequest.
        try {
            HttpRequest peticionGet = HttpRequest.newBuilder()
                    .uri(new URI(ApiUrl))
                    .GET()
                    .build();
            //3.Envíar la petición utilizando el cliente HTTPClient
            //creado.
            //4.Almacenar la respuesta de la petición.
            HttpResponse<String> respuestaGet = cliente.send(peticionGet, BodyHandlers.ofString());

            //5.Programar en base a la respuesta de la petición.
            if (respuestaGet.statusCode() == 200) {
                String jsonRespuesta = respuestaGet.body();
                //System.out.println(jsonRespuesta);

                Type tipoArray = new TypeToken<ArrayList<Registro>>() {
                }.getType();
                ArrayList<Registro> registroLista = gson.fromJson(jsonRespuesta, tipoArray);
                return registroLista;

            }
        } catch (Exception e) {
            System.out.println(e.getMessage());

        }
        return null;
    }

    public boolean registrarRegistro(Registro registro) {
        String parametros = construirParametros(registro);
        System.out.println("Parámetros POST Registro: " + parametros);
        try {
            // Construir la petición POST
            HttpRequest peticionPost = HttpRequest.newBuilder()
                    .uri(new URI(ApiUrl))
                    .header("Content-Type",
                            "application/x-www-form-urlencoded")
                    .POST(BodyPublishers.ofString(parametros))
                    .build();
            // 1. enviar la petición con el cliente
            // 2. almacenar la respuesta
            HttpResponse<String> respuesta = cliente.send(peticionPost,
                    BodyHandlers.ofString());
            System.out.println("Código de respuesta POST Registro: " + respuesta.statusCode());
            System.out.println("Cuerpo de respuesta POST Registro: " + respuesta.body());
            if (respuesta.statusCode() == 200) {
                return true;
            }
        } catch (Exception e) {
            System.out.println("Error en registrarRegistro: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public boolean eliminarRegistro(int id) {
        String urlBorrar = construirConsulta("ID=" + id);
        System.out.println("URL DELETE Registro: " + urlBorrar);
        try {
            // 1. Construir la petición DELETE
            HttpRequest peticionDelete = HttpRequest.newBuilder()
                    .uri(new URI(urlBorrar))
                    .DELETE()
                    .build();
            // 2. Enviar la petición con el cliente
            // 3. Almacenar la respuesta
            HttpResponse<String> respuesta = cliente.send(peticionDelete,
                    BodyHandlers.ofString());
            System.out.println("Código de respuesta DELETE Registro: " + respuesta.statusCode());
            System.out.println("Cuerpo de respuesta DELETE Registro: " + respuesta.body());
            // 4. Programar utilizando la respuesta
            if (respuesta.statusCode() == 200) {
                return true;
            }
        } catch (Exception e) {
            System.out.println("Error en eliminarRegistro: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public boolean editarRegistro(Registro registro) {
        String urlEditar = construirConsulta(construirParametros(registro));
        System.out.println("URL PUT Registro: " + urlEditar);
        try {
            // 1. Construir la petición PUT
            HttpRequest peticionPut = HttpRequest.newBuilder()
                    .uri(new URI(urlEditar))
                    .PUT(BodyPublishers.noBody())
                    .build();
            // 2. Enviar la petición con el cliente
            // 3. Almacenar la respuesta
            HttpResponse<String> respuesta = cliente.send(peticionPut,
                    BodyHandlers.ofString());
            System.out.println("Código de respuesta PUT Registro: " + respuesta.statusCode());
            System.out.println("Cuerpo de respuesta PUT Registro: " + respuesta.body());
            // 4. Programar utilizando la respuesta
            if (respuesta.statusCode() == 200) {
                return true;
            }
        } catch (Exception e) {
            System.out.println("Error en editarRegistro: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public ArrayList<Registro> buscarRegistros(String cedula) {
        //2.Crear la petición deseada (GET, POST, PUT, DELETE, etc)con la clase HTTPRequest.
        try {
            String urlBuscar = construirConsulta("Cedula=" + cedula);
            HttpRequest peticionGetBuscar = HttpRequest.newBuilder()
                    .uri(new URI(urlBuscar))
                    .GET()
                    .build();
            //3.Envíar la petición utilizando el cliente HTTPClient
            //creado.
            //4.Almacenar la respuesta de la petición.
            HttpResponse<String> respuestaGet = cliente.send(peticionGetBuscar, BodyHandlers.ofString());

            //5.Programar en base a la respuesta de la petición.
            if (respuestaGet.statusCode() == 200) {
                String jsonRespuesta = respuestaGet.body();
                //System.out.println(jsonRespuesta);

                Type tipoArray = new TypeToken<ArrayList<Registro>>() {
                }.getType();
                ArrayList<Registro> registroLista = gson.fromJson(jsonRespuesta, tipoArray);
                return registroLista;

            }
        } catch (Exception e) {
            System.out.println(e.getMessage());

        }
        return null;
    }

    public String construirConsulta(String parametros) {
        return ApiUrl + "?" + parametros;
    }

    public String construirParametros(Registro registro) {
        return "ID=" + registro.getId()
                + "&nombreProducto=" + registro.getNombreProducto()
                + "&Cedula=" + registro.getCedula();
    }
}
