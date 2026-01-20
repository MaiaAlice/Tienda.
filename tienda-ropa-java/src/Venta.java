import java.util.ArrayList;
import java.util.Date;

public class Venta {
    int numeroFactura;
    Date fecha;
    ArrayList<Producto> productos;
    ArrayList<Integer> cantidades;

    public Venta(int numeroFactura) {
        this.numeroFactura = numeroFactura;
        this.fecha = new Date();
        this.productos = new ArrayList<>();
        this.cantidades = new ArrayList<>();
    }

    public void agregarProducto(Producto p, int cantidad) {
        productos.add(p);
        cantidades.add(cantidad);
    }

    public double calcularSubtotal() {
        double total = 0;
        for (int i = 0; i < productos.size(); i++) {
            total += productos.get(i).precio * cantidades.get(i);
        }
        return total;
    }

    public double calcularIVA() {
        return calcularSubtotal() * 0.10; // IVA Paraguay 10%
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularIVA();
    }

    public int getNumeroFactura() {
        return numeroFactura;
    }

    public Date getFecha() {
        return fecha;
    }
}