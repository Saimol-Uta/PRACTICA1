/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Cliente;

import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.ArrayList;
import java.lang.reflect.Type;
import com.google.gson.reflect.TypeToken;

/**
 *
 * @author saimo
 */
public class ClienteCotroller {
    
    private final Gson gson = new Gson();
    private final HttpClient httpclient = HttpClient.newHttpClient();
    private final String apiURL = "http://localhost/ApiProducto/Api.php";
    

    public ArrayList<Estudiante> obtenerClientes() {
        try {
            HttpRequest peticionGet = HttpRequest.newBuilder()
                    .uri(new URI(apiURL))
                    .GET()
                    .build();
            HttpResponse<String> respuestaGet = httpclient.send(peticionGet, BodyHandlers.ofString());

            if (respuestaGet.statusCode() == 200) {
                String jsonRespuesta = respuestaGet.body();
                Type tipoArray = new TypeToken<ArrayList<Estudiante>>() {}.getType();
                return gson.fromJson(jsonRespuesta, tipoArray);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public boolean registrarCliente(Estudiante cliente) {
        String parametros = "Cedula=" + cliente.getCedula() + "&Nombre=" + cliente.getNombre();
        try {
            HttpRequest peticionPost = HttpRequest.newBuilder()
                    .uri(new URI(apiURL))
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .POST(BodyPublishers.ofString(parametros))
                    .build();
            HttpResponse<String> respuesta = httpclient.send(peticionPost, BodyHandlers.ofString());
            return respuesta.statusCode() == 200;
        } catch (Exception e) {
            System.out.println(e);
        }
        return false;
    }

    public boolean eliminarCliente(String cedula) {
        String urlBorrar = apiURL + "?Cedula=" + cedula;
        try {
            HttpRequest peticionDelete = HttpRequest.newBuilder()
                    .uri(new URI(urlBorrar))
                    .DELETE()
                    .build();
            HttpResponse<String> respuesta = httpclient.send(peticionDelete, BodyHandlers.ofString());
            return respuesta.statusCode() == 200;
        } catch (Exception e) {
            System.out.println(e);
        }
        return false;
    }

    public boolean editarCliente(Estudiante cliente) {
        String parametros = "Cedula=" + cliente.getCedula() + "&Nombre=" + cliente.getNombre();
        try {
            HttpRequest peticionPut = HttpRequest.newBuilder()
                    .uri(new URI(apiURL + "?" + parametros))
                    .PUT(BodyPublishers.noBody())
                    .build();
            HttpResponse<String> respuesta = httpclient.send(peticionPut, BodyHandlers.ofString());
            return respuesta.statusCode() == 200;
        } catch (Exception e) {
            System.out.println(e);
        }
        return false;
    }
}
