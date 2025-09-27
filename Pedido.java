/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Date;
import java.util.Map;

/**
 *
 * @author maria
 */
public class Pedido {
    int numeroPedido;
    Date fecha;
    Map<Producto, Integer> productos; //varios productos y sus cantidades
    Cliente unCliente; //Asociar el cliente que realiza el pedido
    float monto;

    public float getMonto() {
        return monto;
    }

    public void setMonto(float monto) {
        this.monto = monto;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Map<Producto, Integer> getProductos() {
        return productos;
    }

    public void setProductos(Map<Producto, Integer> productos) {
        this.productos = productos;
    }

    public Cliente getUnCliente() {
        return unCliente;
    }

    public void setUnCliente(Cliente unCliente) {
        this.unCliente = unCliente;
    }

    public Pedido(int numeroPedido, Date fecha, Map<Producto, Integer> productos,float monto, Cliente unCliente) {
        this.numeroPedido = numeroPedido;
        this.fecha = fecha;
        this.productos = productos;
        this.monto=monto;
        this.unCliente = unCliente;
    }

    public Pedido() {
    }
    
    
    
}
