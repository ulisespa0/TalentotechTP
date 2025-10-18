import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class App {

    Scanner scanner;
    ArrayList<Pedido> pedidos;
    ArrayList<Producto> productos;
    String menu = """ 
            1) Agregar producto
            2) Listar productos
            3) Buscar/Actualizar producto
            4) Eliminar producto
            5) Crear un pedido
            6) Listar pedidos
            7) Salir
            
            Elija una opción:
            """;

    public App() {
        scanner = new Scanner(System.in);
    }

    private void cargarPedidos() {
        pedidos = new ArrayList<>();
        try (Scanner scan = new Scanner(Paths.get("src/resources/pedidos.csv"))) {
            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                String[] parts = line.split(";");
                Integer id = Integer.valueOf(parts[0]);
                ArrayList<Producto> prods = new ArrayList<>();
                for (int i = 1; i < parts.length; i = i + 3) {
                    String nombre = parts[i];
                    Double precio = Double.valueOf(parts[i + 1]);
                    Integer cantidad = Integer.valueOf(parts[i + 2]);
                    prods.add(new Producto(nombre, precio, cantidad));
                }
                pedidos.add(new Pedido(id, prods));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void cargarProductos() {
        productos = new ArrayList<>();
        try (Scanner scan = new Scanner(Paths.get("src/resources/productos.csv"))) {
            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                String[] parts = line.split(";");
                String nombre = parts[0];
                Double precio = Double.valueOf(parts[1]);
                Integer stock = Integer.valueOf(parts[2]);
                productos.add(new Producto(nombre, precio, stock));
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public void inicio() {
        Scanner scannerMenu = new Scanner(System.in);
        cargarProductos();
        cargarPedidos();
        int opcion = 0;
        boolean end = false;
        while (!end) {
            boolean inputValido = false;

            while (!inputValido) {
                try {
                    System.out.println(menu);
                    opcion = scannerMenu.nextInt();
                    inputValido = true;
                } catch (InputMismatchException e) {
                    System.out.println("No se admiten caracteres, solo numeros");
                    scannerMenu.nextLine();
                    continue;
                }
            }
            switch (opcion) {
                case 1 -> agregarProducto();
                case 2 -> listarProductos();
                case 3 -> actualizarProducto();
                case 4 -> eliminarProducto();
                case 5 -> crearPedido();
                case 6 -> listarPedidos();
                case 7 -> end = true;
                default -> System.out.println("Ese numero no corresponde a ninguna opción");
            }
        }
        System.out.println("Graciaas por usar la app");
    }

    public void agregarProducto() {
        String nombre = "";
        double precio = 0.00;
        int stock = 0;
        try {
            System.out.println("Nombre");
            nombre = scanner.next();
            System.out.println("Precio");
            precio = scanner.nextDouble();
            System.out.println("Stock");
            stock = scanner.nextInt();

        } catch (Exception e) {
            System.out.println("Se uso un tipo de dato incorrecto");
            System.out.println(e.getMessage());
        }
        Producto prod = new Producto(nombre, precio, stock);
        productos.add(prod);
    }

    public void listarProductos() {
        System.out.println("Productos disponibles: ");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println(i + ": " + productos.get(i).toString());
        }
        System.out.println("");
    }

    public void actualizarProducto() {
        Producto enCuestion = null;
        System.out.println("Presione 1 para buscar por ID, 2 para buscar por nombre");
        int op = scanner.nextInt();
        if (op == 1) {
            System.out.println("Id del producto:");
            int id = scanner.nextInt();
            if (id >= productos.size()) {
                System.out.println("Ningun producto corresponde con ese Id");
            } else {
                enCuestion = productos.get(id);
            }
        } else if (op == 2) {
            System.out.println("Nombre del producto deseado a modificar?");
            String n = scanner.next();
            for (Producto p : productos) {
                if (p.getNombre().equals(n)) {
                    enCuestion = p;
                    break;
                }
            }
        }
        if (enCuestion != null) {
            System.out.println("Producto encontrado: " + enCuestion);
            System.out.println("1 si Desea Modificar el precio/stock, 2 para abandonar actividad");
            op = scanner.nextInt();
            if (op == 1) {
                boolean valoresCorrectos = false;
                while (!valoresCorrectos) {
                    try {
                        System.out.println("Seleccione nuevo precio, ingrese un numero negativo para no modificarlo: ");
                        double pre = scanner.nextDouble();
                        if (pre >= 0.00) {
                            enCuestion.setPrecio(pre);
                        }
                        valoresCorrectos = true;
                    } catch (Exception e) {
                        System.out.println("Valor incorrecto, ingrese un número");
                        scanner.nextLine();
                    }

                }
                valoresCorrectos = false;
                while (!valoresCorrectos) {
                    try {
                        System.out.println("Seleccione nuevo stock, ingrese un numero negativo para no modifcarlo: ");
                        int sto = scanner.nextInt();
                        if (sto >= 0) {
                            enCuestion.setStock(sto);
                        }
                        valoresCorrectos = true;
                    } catch (Exception e) {
                        System.out.println("Valor incorrecto, ingrese un número");
                        scanner.nextLine();
                    }
                }
                System.out.println("Producto modificado correctamente");
            } else {
                System.out.println("Abadonando actividad");
            }
        } else {
            System.out.println("Producto no encontrado");
        }
    }

    public void eliminarProducto() {
        Producto enCuestion = null;
        System.out.println("Presione 1 para buscar por ID, 2 para buscar por nombre");
        int op = scanner.nextInt();
        if (op == 1) {
            System.out.println("Id del producto:");
            int id = scanner.nextInt();
            if (id >= productos.size()) {
                System.out.println("Ningun producto corresponde con ese Id");
            } else {
                enCuestion = productos.get(id);
            }
        } else if (op == 2) {
            System.out.println("Nombre del producto deseado a modificar?");
            String n = scanner.nextLine();
            for (Producto p : productos) {
                if (p.getNombre().equals(n)) {
                    enCuestion = p;
                    break;
                }
            }
        }
        if (enCuestion != null) {
            System.out.println("Producto encontrado, presione 1 para confirmar el eliminar");
            op = scanner.nextInt();
            try {
                if (op == 1) {
                    enCuestion = null;
                }
            } catch (Exception e) {
                System.out.println("Ingrese un numero, 1 para eliminar, otro para no hacerlo");
                scanner.nextLine();
            }
        }

    }

    public void crearPedido() {
        ArrayList<Producto> prods = new ArrayList<>();
        int cantidad = 0;
        while(true)
        {
            try {
                System.out.println("Cuantos productos van a agregarse?");
                cantidad = scanner.nextInt();
                break;
            } catch (Exception e) {
                System.out.println("Datos invalidos. Ingresar un número");
                scanner.nextLine();
            }
        }
        for (int i = 0; i < cantidad; i++) {
            try {
                System.out.println("id del producto?");
                Integer id = scanner.nextInt();
                if(id >= productos.size()) {
                    throw new IndexOutOfBoundsException();
                }
                Producto selected = productos.get(id);
                System.out.println("Cantidad del producto seleccionado");
                Integer prodCant = scanner.nextInt();
                selected.restarStock(prodCant);
                Producto guardar = new Producto(selected.getNombre(), selected.getPrecio(), prodCant);
                prods.add(guardar);
            } catch (Exception e) {
                if (e.getClass() == InsufficientStock.class){
                    System.out.println("El producto seleccionado no contiene suficiente stock. Volviendo al menu");
                    break;
                } else {
                    System.out.println("Hubo un error de ingreso de datos. Volviendo al menu");
                }

            }
            finally {
                scanner.nextLine();
            }
        }
        pedidos.add(new Pedido(pedidos.size(), prods));
    }

    public void listarPedidos() {
        for (int i = 0; i < pedidos.size(); i++) {
            System.out.println("\n Pedido Id: " + pedidos.get(i).getId());
            System.out.println("Productos");
            ArrayList<Producto> prods = pedidos.get(i).getProductosPedido();
            for (Producto p : prods) {
                System.out.println(p.toString());
            }
        }
    }

}
