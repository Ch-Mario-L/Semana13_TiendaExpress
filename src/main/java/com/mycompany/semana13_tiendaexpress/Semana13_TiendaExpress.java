
package com.mycompany.semana13_tiendaexpress;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Semana13_TiendaExpress {

     // Método para mostrar el menú
    static void mostrarMenu() {
        System.out.println("===== TIENDA EXPRESS =====");
        System.out.println("1. Agregar producto");
        System.out.println("2. Ver carrito");
        System.out.println("3. Pagar");
        System.out.println("4. Salir");
        System.out.print("Elige una opcion: ");
    }

    // Leer opción del usuario
    static int leerOpcion(Scanner sc) {
        int opcion = sc.nextInt();
        sc.nextLine(); // limpiar buffer
        return opcion;
    }

    // Agregar producto al carrito
    static void agregarProducto(List<Double> carrito, double precio) {
        carrito.add(precio);
        System.out.println("Producto agregado con precio: $" + precio);
    }

    // Calcular total con impuesto
    static double total(double base, double impuesto) {
        return base + (base * impuesto);
    }

    // Confirmar compra con correo
    static void confirmarCompra(String correo, double total) {
        System.out.println("\n===== REPORTE DE COMPRA =====");
        System.out.println("Correo cliente: " + correo);
        System.out.println("Total pagado: $" + total);
        System.out.println("Gracias por su compra en Tienda Express!");
    }

    // Proceso de pagar
    static void pagar(List<Double> carrito, Scanner sc) {
        if (carrito.isEmpty()) {
            System.out.println("El carrito esta vacio, no se puede pagar.");
            return;
        }

        double suma = 0;
        for (double precio : carrito) {
            suma += precio;
        }

        double totalFinal = total(suma, 0.12); // impuesto 12%

        System.out.print("Ingrese su correo: ");
        String correo = sc.nextLine();

        // Validación simple de correo
        if (!correo.contains("@") || !correo.contains(".")) {
            System.out.println("Correo inválido. Compra cancelada.");
            return;
        }

        confirmarCompra(correo, totalFinal);
        carrito.clear();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> carrito = new ArrayList<>();

        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion(sc);

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese precio del producto: ");
                    double precio = sc.nextDouble();
                    sc.nextLine(); // limpiar buffer
                    agregarProducto(carrito, precio);
                    break;
                case 2:
                    System.out.println("Carrito actual: " + carrito);
                    break;
                case 3:
                    pagar(carrito, sc);
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no valida.");
            }
        } while (opcion != 4);

        sc.close();
    }
}
