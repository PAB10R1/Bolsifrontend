package com.umg.spotify.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Date;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class VentaModel {

    // Campos que vienen del backend
    private int id_venta;
    private Date fecha;
    private double total;

    // Solo para enviar al backend
    private List<DetalleVentaModel> detalles;

    // Constructor vacío
    public VentaModel() { }

    // Getters y setters de los campos de backend
    public int getId_venta() { return id_venta; }
    public void setId_venta(int id_venta) { this.id_venta = id_venta; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    // Getter y setter de detalles (para enviar al backend)
    public List<DetalleVentaModel> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleVentaModel> detalles) { this.detalles = detalles; }
}
