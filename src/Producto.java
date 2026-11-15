/**
 * Clase Producto (clase derivada de Concepto)
 * Representa un producto que se adquiere por cantidad.
 * Hereda los atributos y métodos de Concepto e incorpora un atributo
 * propio, la cantidad de piezas, así como un metodo para determinar
 * el importe total de la compra.
 * Autor: Susan Irene Pereyra Reyna
 */
public class Producto extends Concepto {

    // Atributo exclusivo de la clase derivada
    private int cantidad;

    // Constructor: invoca al constructor de la clase base mediante super
    // y posteriormente asigna el atributo propio
    public Producto(String descripcion, double precio, double tasaIva, int cantidad) {
        super(descripcion, "Producto", precio, tasaIva);
        this.cantidad = cantidad;
    }

    // Metodo exclusivo: determina el importe total según la cantidad de piezas.
    // Reutiliza el metodo calcularTotal(), heredado de Concepto
    public double calcularImporteTotal() {
        return calcularTotal() * cantidad;
    }

    // Metodo sobrescrito: presenta la información de la clase base
    // y complementa con los datos propios del producto
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Importe total: $" + calcularImporteTotal());
        System.out.println("---------------------------");
    }
}