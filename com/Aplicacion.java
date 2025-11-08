package com;
import clases.*;

public class Aplicacion {
    public static void main(String[] args) {

        TiendaElectronica tienda = new TiendaElectronica();

        Televisor tv = new Televisor("Televisor Samsung", 350000, 5, 42, "4K");
        ComputadoraPortatil laptop = new ComputadoraPortatil("Laptop HP", 500000, 3, "HP", 16, "VICTUS 15-FA1097LA");
        ProductoElectrodomestico microondas = new ProductoElectrodomestico("Microondas Samsung", 80000, 2);

        tienda.agregarProducto(tv);
        tienda.agregarProducto(laptop);
        tienda.agregarProducto(microondas);

        tienda.realizarVenta("Televisor Samsung");
        tienda.realizarVenta("Microondas Samsung");
        tienda.realizarVenta("Microondas Samsung");
        tienda.realizarVenta("Microondas Samsung");

        tienda.mostrarProductos();
    }
}
