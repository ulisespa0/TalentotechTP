public class Producto {

    private String nombre;
    private Double precio;
    private Integer stock;

    public Producto(String nombre, Double precio, Integer stock){
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        if(precio < 0)
        {

        }
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public void restarStock(Integer stock) throws InsufficientStock {
        if(stock > this.stock){
            throw new InsufficientStock();
        }
        this.stock -= stock;
    }

    @Override
    public String toString(){
        return "Nombre: " + this.nombre + ", Precio: " + this.precio + ", Stock: " + this.stock;
    }
}
