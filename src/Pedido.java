import java.util.ArrayList;

public class Pedido {

    private Integer id;
    private ArrayList<Producto> productosPedido;

    public Pedido(Integer id, ArrayList<Producto> productos) {
        this.id = id;
        this.productosPedido = productos;
    }

    public Integer getId() {
        return id;
    }

    public ArrayList<Producto> getProductosPedido() {
        return productosPedido;
    }

    public Double calcularCosto(){
        double costo = 0.00;
        for(Producto p : productosPedido){
            costo += p.getPrecio() * p.getStock();
        }
        return costo;
    }


}
