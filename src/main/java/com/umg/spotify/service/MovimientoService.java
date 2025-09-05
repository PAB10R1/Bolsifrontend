package com.umg.spotify.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.umg.spotify.model.MovimientoModel;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.classic.methods.HttpDelete;
import org.apache.hc.client5.http.classic.methods.HttpPut;
import org.apache.hc.client5.http.entity.EntityBuilder;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.ContentType;

import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class MovimientoService {

    private static final String BASE_URL = "https://bolsiplasticos.onrender.com/api/movement";
    private static final ObjectMapper mapper = new ObjectMapper();

    // GET todos los movimientos (opcional por tipo)
    public List<MovimientoModel> getMovimientos() throws Exception {
            try (CloseableHttpClient movimiento = HttpClients.createDefault()) {
                HttpGet request = new HttpGet(BASE_URL+"/getAll/"); //como cuando escribimos en thunder el URL
                ClassicHttpResponse response = (ClassicHttpResponse) movimiento.execute(request); // el execute request equivale dale enter
                InputStream is = response.getEntity().getContent(); //pide el contenido del json que normalmente nos muestra thunder
                return mapper.readValue(is, new TypeReference<List<MovimientoModel>>() {});//esta funcion de mapeo empareja la info obtenida con el model que creamos aca
            }
    }

    // GET por ID
    public MovimientoModel getMovimientoById(int id) throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            String url = BASE_URL + "/getById/" + id;
            HttpGet request = new HttpGet(url);

            ClassicHttpResponse response = (ClassicHttpResponse) client.execute(request);
            InputStream is = response.getEntity().getContent();

            return mapper.readValue(is, MovimientoModel.class);
        }
    }

    // POST crear movimiento
    public MovimientoModel createMovimiento(MovimientoModel m) throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost request = new HttpPost(BASE_URL + "/create");
            String json = mapper.writeValueAsString(m);

            System.out.println("JSON que se enviará: " + json);

            request.setEntity(EntityBuilder.create()
                    .setText(json)
                    .setContentType(ContentType.APPLICATION_JSON)
                    .build());

            ClassicHttpResponse response = (ClassicHttpResponse) client.execute(request);
            InputStream is = response.getEntity().getContent();

            return mapper.readValue(is, MovimientoModel.class);
        }
    }

    // PUT actualizar movimiento
    public MovimientoModel updateMovimiento(int id, MovimientoModel m) throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPut request = new HttpPut(BASE_URL + "/update/" + id);
            String json = mapper.writeValueAsString(m);

            request.setEntity(EntityBuilder.create()
                    .setText(json)
                    .setContentType(ContentType.APPLICATION_JSON)
                    .build());

            ClassicHttpResponse response = (ClassicHttpResponse) client.execute(request);
            InputStream is = response.getEntity().getContent();

            return mapper.readValue(is, MovimientoModel.class);
        }
    }

    // DELETE movimiento
    public void deleteMovimiento(int id) throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpDelete request = new HttpDelete(BASE_URL + "/delete/" + id);
            client.execute(request).close();
        }
    }

    // GET balance de movimientos
    public int getBalance() throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            String url = BASE_URL + "/balance";
            HttpGet request = new HttpGet(url);

            ClassicHttpResponse response = (ClassicHttpResponse) client.execute(request);
            InputStream is = response.getEntity().getContent();

            // La API devuelve un objeto { gastoTotal: ... }
            return mapper.readTree(is).get("gastoTotal").asInt();
        }
    }
}