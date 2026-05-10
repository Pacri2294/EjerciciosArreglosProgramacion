package Ejercicio9.IngresarProductos;

import java.util.Scanner;

public class MainIngresarProductos {
    public static void main(String[] args) {
        String nombreProducto;
        double precio;
        int stock;
        int opc = 0;
        int contadorProductos = 0;

        final int MAX = 4;
        Scanner sc = new Scanner(System.in);
        ProductoDigital nuevosProductos[] = new ProductoDigital[MAX];

        do {
            menu();
            opc = Integer.parseInt(sc.nextLine());

            switch (opc) {
                case 1: {
                    if (contadorProductos < MAX) {
                        System.out.println("Ingrese el nombre del producto " + (contadorProductos + 1) + ":");
                        nombreProducto = sc.nextLine();
                        System.out.println("Ingrese el precio: ");
                        precio = Double.parseDouble(sc.nextLine());
                        System.out.println("Ingrese el stock: ");
                        stock = Integer.parseInt(sc.nextLine());

                        nuevosProductos[contadorProductos] = new ProductoDigital(nombreProducto, precio, stock);
                        contadorProductos++;
                        System.out.println("Producto ingresado con exito");
                    } else {
                        System.out.println("No hay mas memoria");
                    }
                } break;

                case 2: {
                    System.out.println("Ingrese el numero del producto que desea modificar: ");
                    int indiceProductoModf = Integer.parseInt(sc.nextLine());
                    int indiceReal = indiceProductoModf - 1;

                    if (indiceReal >= 0 && indiceReal < contadorProductos) {
                        System.out.println("\nDatos actuales del producto que va a modificar:");
                        nuevosProductos[indiceReal].mostrarInfo();

                        System.out.println("\nIngrese el nuevo nombre del producto: ");
                        String nombreCambio = sc.nextLine();

                        //Aqui se uso IA para consultar la razon por la cual no se guardaba el nuevo nombre que se estaba asignando
                        //lo cual dio como resultado que tocaba usar get precio y stock para hacer la instanciacion, formalmente se llama
                        //reasignación de referencia para despues sobreescribir el espacio con un nuevo objeto que tenga el nuevo nombre
                        double precioActual = nuevosProductos[indiceReal].getPrecio();
                        int stockActual = nuevosProductos[indiceReal].getStock();

                        nuevosProductos[indiceReal] = new ProductoDigital(nombreCambio, precioActual, stockActual);
                        System.out.println("Producto modificado con exito");
                    } else {
                        System.out.println("Ese producto no existe.");
                    }
                } break;

                case 3: {
                    System.out.println("Ingrese el numero del producto que desea modificar: ");
                    int indiceProductoModf = Integer.parseInt(sc.nextLine());
                    int indiceReal = indiceProductoModf - 1;

                    if (indiceReal >= 0 && indiceReal < contadorProductos) {
                        System.out.println("Precio actual: " + nuevosProductos[indiceReal].getPrecio());
                        System.out.println("Ingrese el nuevo precio: ");
                        double nuevoPrecio = Double.parseDouble(sc.nextLine());

                        if (nuevosProductos[indiceReal].getPrecio() == nuevoPrecio) {
                            System.out.println("No se pudo cambiar, es el mismo precio");
                        } else {
                            nuevosProductos[indiceReal].setPrecio(nuevoPrecio);
                            System.out.println("Precio modificado con exito");
                        }
                    } else {
                        System.out.println("Ese producto no existe.");
                    }
                } break;

                case 4: {
                    System.out.println("Ingrese el numero del producto que desea modificar: ");
                    int indiceProductoModf = Integer.parseInt(sc.nextLine());
                    int indiceReal = indiceProductoModf - 1;

                    if (indiceReal >= 0 && indiceReal < contadorProductos) {
                        System.out.println("Stock actual: " + nuevosProductos[indiceReal].getStock());
                        System.out.println("Ingrese el nuevo stock: ");
                        int nuevoStock = Integer.parseInt(sc.nextLine());

                        if (nuevosProductos[indiceReal].getStock() == nuevoStock) {
                            System.out.println("No se pudo cambiar, es el mismo stock");
                        } else {
                            nuevosProductos[indiceReal].setStock(nuevoStock);
                            System.out.println("Stock modificado con exito");
                        }
                    } else {
                        System.out.println("Ese producto no existe.");
                    }
                } break;

                case 5: {
                    System.out.println("******* Lista de productos*******");
                    if (contadorProductos == 0) {
                        System.out.println("No hay productos registrados.");
                    } else {
                        for (int i = 0; i < contadorProductos; i++) {
                            System.out.println("\nProducto " + (i + 1) + ":");
                            nuevosProductos[i].mostrarInfo();
                        }
                    }
                } break;

                case 6: {
                    System.out.println("Gracias por usar, adiosss");
                } break;

                default:
                    System.out.println("Opcion no valida");
            }

        } while (opc != 6);
    }

    public static void menu() {
        System.out.println("\n******Menu******");
        System.out.println("1. Ingresar productos");
        System.out.println("2. Modificar nombre de producto");
        System.out.println("3. Modificar precio");
        System.out.println("4. Modificar stock");
        System.out.println("5. Mostrar todos los productos");
        System.out.println("6. Salir");
        System.out.println("Ingrese una opcion: ");
    }
}