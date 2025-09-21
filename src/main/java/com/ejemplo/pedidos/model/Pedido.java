package com.ejemplo.pedidos.model;

public class Pedido {
    private int id;
    private String usuario;
    private String producto;

    public Pedido(int id, String usuario, String producto) {
        this.id = id;
        this.usuario = usuario;
        this.producto = producto;
    }

    public int getId() { return id; }
    public String getUsuario() { return usuario; }
    public String getProducto() { return producto; }
}
