import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static int contadorFacturas = 1;
    static ArrayList<Venta> ventas = new ArrayList<>();

    public static void generarFacturaArchivo(Venta venta) {
        try {
            java.io.File carpeta = new java.io.File("facturas");
            if (!carpeta.exists()) carpeta.mkdir();

            java.io.PrintWriter pw = new java.io.PrintWriter(
                new java.io.FileWriter("facturas/factura_" + venta.getNumeroFactura() + ".txt")
            );

            pw.println("TIENDA DE ROPA");
            pw.println("Factura N°: " + venta.getNumeroFactura());
            pw.println("Fecha: " + venta.getFecha());
            pw.println("--------------------------------");

            for (int i = 0; i < venta.productos.size(); i++) {
                Producto p = venta.productos.get(i);
                int cant = venta.cantidades.get(i);
                pw.println(p.nombre + " x" + cant + " = Gs. " + (p.precio * cant));
            }

            pw.println("--------------------------------");
            pw.println("Subtotal: Gs. " + venta.calcularSubtotal());
            pw.println("IVA 10%: Gs. " + venta.calcularIVA());
            pw.println("TOTAL: Gs. " + venta.calcularTotal());

            pw.close();
        } catch (Exception e) {
            System.out.println("❌ Error al generar factura");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Producto> productos = ArchivoUtil.cargarProductos();
        int opcion;

        do {
            System.out.println("\n=== TIENDA DE ROPA ===");
            System.out.println("1. Agregar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Vender producto");
            System.out.println("4. Reporte de ventas");
            System.out.println("5. Salir");
            System.out.print("Elegí una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Código: ");
                    String codigo = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();

                    System.out.print("Stock: ");
                    int stock = sc.nextInt();
                    sc.nextLine();

                    Producto p = new Producto(codigo, nombre, precio, stock);
                    productos.add(p);
                    ArchivoUtil.guardarProductos(productos);

                    System.out.println("✔ Producto agregado correctamente");
                    break;

                case 2:
                    if (productos.isEmpty()) {
                        System.out.println("No hay productos cargados.");
                    } else {
                        System.out.println("\n📦 LISTA DE PRODUCTOS:");
                        for (Producto pr : productos) {
                            System.out.println(
                                pr.codigo + " | " +
                                pr.nombre + " | Gs. " +
                                pr.precio + " | Stock: " +
                                pr.stock
                            );
                        }
                    }
                    break;

                case 3:
                    if (productos.isEmpty()) {
                        System.out.println("No hay productos para vender.");
                        break;
                    }

                    Venta venta = new Venta(contadorFacturas);
                    String seguir = "s";

                    do {
                        System.out.println("\nSeleccione producto por código:");
                        for (Producto pr : productos) {
                            System.out.println(pr.codigo + " | " + pr.nombre + " | Stock: " + pr.stock);
                        }

                        System.out.print("Código: ");
                        String cod = sc.nextLine();

                        Producto elegido = null;
                        for (Producto pr : productos) {
                            if (pr.codigo.equals(cod)) {
                                elegido = pr;
                                break;
                            }
                        }

                        if (elegido == null) {
                            System.out.println("Código inválido");
                            continue;
                        }

                        System.out.print("Cantidad: ");
                        int cant = sc.nextInt();
                        sc.nextLine();

                        if (cant > elegido.stock) {
                            System.out.println("Stock insuficiente");
                            continue;
                        }

                        elegido.stock -= cant;
                        venta.agregarProducto(elegido, cant);
                        ArchivoUtil.guardarProductos(productos);

                        System.out.print("¿Agregar otro producto? (s/n): ");
                        seguir = sc.nextLine();

                    } while (seguir.equalsIgnoreCase("s"));

                    ventas.add(venta);
                    generarFacturaArchivo(venta);
                    contadorFacturas++;

                    System.out.println("✔ Venta registrada y factura generada");
                    break;

                case 4:
                    if (ventas.isEmpty()) {
                        System.out.println("No hay ventas registradas");
                    } else {
                        System.out.println("\n📊 REPORTE DE VENTAS:");
                        for (Venta v : ventas) {
                            System.out.println(
                                "Factura N° " + v.getNumeroFactura() +
                                " | Total: Gs. " + v.calcularTotal()
                            );
                        }
                    }
                    break;

                case 5:
                    System.out.println("👋 Saliendo del sistema...");
                    break;

                default:
                    System.out.println("❌ Opción inválida");
            }

        } while (opcion != 5);

        sc.close();
    }
}