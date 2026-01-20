import java.io.*;
import java.util.ArrayList;

public class ArchivoUtil {

    public static void guardarProductos(ArrayList<Producto> productos) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("datos/productos.txt"))) {
            for (Producto p : productos) {
                pw.println(p.codigo + ";" + p.nombre + ";" + p.precio + ";" + p.stock);
            }
        } catch (IOException e) {
            System.out.println("Error al guardar productos");
        }
    }

    public static ArrayList<Producto> cargarProductos() {
        ArrayList<Producto> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("datos/productos.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                Producto p = new Producto(
                        datos[0],
                        datos[1],
                        Double.parseDouble(datos[2]),
                        Integer.parseInt(datos[3])
                );
                lista.add(p);
            }
        } catch (IOException e) {
            // si no existe el archivo, no pasa nada
        }

        return lista;
    }
}