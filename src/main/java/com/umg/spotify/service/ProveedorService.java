
package com.umg.spotify.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.umg.spotify.model.ProveedorModel;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.classic.methods.HttpDelete;
import org.apache.hc.client5.http.classic.methods.HttpPut;
import org.apache.hc.client5.http.entity.EntityBuilder; //para almacenar temporalmente
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient; //para cerrar la conexion al api
import org.apache.hc.client5.http.impl.classic.HttpClients; //para recibir las peticiones de clientes
import org.apache.hc.core5.http.ClassicHttpResponse; //los codigos de respuesta
import org.apache.hc.core5.http.ContentType;//Para manejar el tipo de contenido que devuelve el API, (que tipo de bodys va a mandar, XML O JSON)

import java.io.InputStream;//consumir en el momento para agilizar datos, se llena mientras se carga
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;//para usar estructuras de datos


public class ProveedorService {
    private static final String BASE_URL = "https://bolsiplasticos.onrender.com/api/provider"; // hasta donde esta el .com es lo de render, luego pones el /api/lo que sea que le hayas puesto al de routes
    private static final ObjectMapper mapper = new ObjectMapper(); //generas el mapper, para emparejar las ondas

    // GET clientes - recorda que de primero el tipo de datos que maneja, luego el nombre (getCancion) y luego por excepciones
    public List<ProveedorModel> getProveedor(String nombre) throws Exception { // esto representa lo que hacemos con thunder
        try (CloseableHttpClient cancion = HttpClients.createDefault()) {

            String url = BASE_URL + "/getAll/"; //primero declaras la url base
            if (nombre != null && !nombre.isEmpty()) {                
                url += "?nombre=" + URLEncoder.encode(nombre, StandardCharsets.UTF_8);//agregas lo del nombre SOLO SI LO NECESITA
            }

            // Creamos el HttpGet con la URL completa
            HttpGet request = new HttpGet(url);
            ClassicHttpResponse response = (ClassicHttpResponse) cancion.execute(request); // el execute request equivale dale enter
            InputStream is = response.getEntity().getContent(); //pide el contenido del json que normalmente nos muestra thunder
            return mapper.readValue(is, new TypeReference<List<ProveedorModel>>() {});//esta funcion de mapeo empareja la info obtenida con el model que creamos aca
        }
    }
    
    public ProveedorModel getProveedorById(int id) throws Exception {
        try (CloseableHttpClient cancion = HttpClients.createDefault()) {
            String url = BASE_URL + "/getById/" + id; // suponiendo que tu backend tenga esta ruta
            HttpGet request = new HttpGet(url);
            
            ClassicHttpResponse response = (ClassicHttpResponse) cancion.execute(request);
            InputStream is = response.getEntity().getContent();
            return mapper.readValue(is, ProveedorModel.class);
        }
    }

    // POST crear cliente - CancionModel es el tipo de dato basicamente
    public ProveedorModel createProveedor(ProveedorModel c) throws Exception {
        try (CloseableHttpClient cancion = HttpClients.createDefault()) {
            HttpPost request = new HttpPost(BASE_URL + "/create");//terminas de hacer la route
            String json = mapper.writeValueAsString(c); //Esto lo mapea como un String bascicamente
            
            System.out.println("JSON que se enviará: " + json); // <-- aquí lo imprimimos

            request.setEntity(EntityBuilder.create()//asigna una nueva entidad, el EntityBuilder 
                    .setText(json)//escribe como un texto
                    .setContentType(ContentType.APPLICATION_JSON) //lo caonvierte a type
                    .build());//construye el json como tal

            ClassicHttpResponse response = (ClassicHttpResponse) cancion.execute(request);// ejecuta el URI
            InputStream is = response.getEntity().getContent();//esto es para que lo devuelva y ver el contenido de la respuesta
            return mapper.readValue(is, ProveedorModel.class);//
        }
    }
    
    public ProveedorModel updateProveedor(int id, ProveedorModel c) throws Exception {
        try (CloseableHttpClient cancion = HttpClients.createDefault()){
            HttpPut request = new HttpPut(BASE_URL+"/update/"+id);
            String json = mapper.writeValueAsString(c);
            
            request.setEntity(EntityBuilder.create()
                    .setText(json)
                    .setContentType(ContentType.APPLICATION_JSON)
                    .build());
            ClassicHttpResponse response = (ClassicHttpResponse) cancion.execute(request);
            InputStream is = response.getEntity().getContent();
            return mapper.readValue(is, ProveedorModel.class);
        }
    }
    
    public void deleteProveedor (int id) throws Exception{
        try (CloseableHttpClient cancion = HttpClients.createDefault()){
            HttpDelete request = new HttpDelete (BASE_URL+"/delete/"+id);
            cancion.execute(request).close();
        }
    }    
}
