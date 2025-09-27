/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import modelo.Pedido;
import modelo.Producto;

/**
 *
 * @author maria
 */
public class PedidoController {
    private TreeMap <Integer, Pedido> coleccionPedidos;
    private TreeMap <Integer, Producto> coleccionProductos;
    
     public PedidoController() {
        coleccionPedidos = new TreeMap<>();
    }
     
    public void agregarPedido(Pedido unPedido){
        coleccionPedidos.put(unPedido.getNumeroPedido(), unPedido);
    }
    
    public void agregarProductoPedido(Producto unProducto, int cantidad){
        coleccionProductos.put(cantidad, unProducto);
    }
       
    public float calcularMonto(){
      float monto_total=0;
      for (Map.Entry<Integer, Producto> entry : coleccionProductos.entrySet()){
          int cantidad = entry.getKey();
          Producto unProducto = entry.getValue();
          monto_total += unProducto.getPrecio() * cantidad;
      }
      return monto_total;
    }
    
    public List<Pedido>getPedidos(){
        return new ArrayList<>(coleccionPedidos.values());
    }
    
    public int generarNumeroPedido(){
        return coleccionPedidos.size() + 1;
    }
    
    
}
