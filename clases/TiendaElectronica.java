package clases;
import java.util.ArrayList;

public class TiendaElectronica {
    private ArrayList<ProductoElectrodomestico> listaDeProductos = new ArrayList<>();

    public void agregarProducto(ProductoElectrodomestico producto){
        listaDeProductos.add(producto);
    }

    public void mostrarProductos(){
        for(ProductoElectrodomestico p : listaDeProductos){
            p.mostrarInformacion();
            System.out.println("");
        }
    }

    public ProductoElectrodomestico buscarProducto(String nombre){
        for(ProductoElectrodomestico p : listaDeProductos){
            if(p.getNombre().equalsIgnoreCase(nombre)){
                return p;
            }
        }
        return null;
    }

    public void realizarVenta(String nombre){
        ProductoElectrodomestico producto = buscarProducto(nombre);
        if(producto != null){
            if(producto.getCantidadDisponible() > 0){
                producto.setCantidadDisponible(producto.getCantidadDisponible() - 1);
            } else {
                System.out.println("Producto agotado.");
            }
        }
    }
}