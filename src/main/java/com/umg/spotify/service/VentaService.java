package com.umg.spotify.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.umg.spotify.model.VentaModel;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.entity.EntityBuilder;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.ContentType;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class VentaService {

    private static final String BASE_URL = "https://bolsiplasticos.onrender.com/api/sell";
    private static final ObjectMapper mapper = new ObjectMapper();

    // GET todas las ventas con detalles
    public List<VentaModel> getVentas() throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL + "/findAll"); // ruta corregida
            ClassicHttpResponse response = (ClassicHttpResponse) client.execute(request);
            InputStream is = response.getEntity().getContent();

            return mapper.readValue(is, new TypeReference<List<VentaModel>>() {});
        }
    }

    // POST crear venta con detalles
    public VentaModel createVenta(VentaModel venta) throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost request = new HttpPost(BASE_URL + "/create");
            String json = mapper.writeValueAsString(venta);
            System.out.println(new ObjectMapper().writeValueAsString(venta));

            request.setEntity(EntityBuilder.create()
                    .setText(json)
                    .setContentType(ContentType.APPLICATION_JSON)
                    .build());

            ClassicHttpResponse response = (ClassicHttpResponse) client.execute(request);
            InputStream is = response.getEntity().getContent();

            return mapper.readValue(is, VentaModel.class);
        }
    }

    // GET ganancia total de todas las ventas
    public double getGananciaTotal() throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL + "/ganancia");
            ClassicHttpResponse response = (ClassicHttpResponse) client.execute(request);
            InputStream is = response.getEntity().getContent();

            return mapper.readTree(is).get("VentaTotal").asDouble();
        }
    }

    // GET balance (ganancia e inversión)
    public Map<String, Double> getBalance() throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL + "/balance");
            ClassicHttpResponse response = (ClassicHttpResponse) client.execute(request);
            InputStream is = response.getEntity().getContent();

            return mapper.readValue(is, new TypeReference<Map<String, Double>>() {});
        }
    }
}