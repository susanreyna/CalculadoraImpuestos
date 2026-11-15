/**
 * Clase Concepto (clase base)
 * Constituye la clase base del sistema, ya que reúne los atributos y
 * comportamientos comunes a todo concepto que causa impuestos: descripcion,
 * precio, tasa de IVA y el cálculo del IVA trasladado.
 * De ella derivan las clases Producto y ServicioProfesional.
 * Autor: Susan Irene Pereyra Reyna
 */
public class Concepto {

    // ===== Atributos =====
    // Se declaran como protected para que las clases derivadas
    // puedan acceder a ellos directamente
    protected String descripcion;
    protected String tipo;       // "Producto" o "Servicio"
    protected double precio;     // precio sin IVA
    protected double tasaIva;    // tasa en porcentaje: 16, 8 o 0

    // ===== Constructor =====
    // Asigna los datos iniciales del concepto.
    // Las clases derivadas lo invocan mediante super(...)
    public Concepto(String descripcion, String tipo, double precio, double tasaIva) {
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.precio = precio;
        this.tasaIva = tasaIva;
    }

    // ===== Métodos heredados por las clases derivadas =====

    // Determina el IVA trasladado, el cual se suma al precio
    public double calcularIva() {
        return precio * tasaIva / 100;
    }

    // Determina el total con IVA a partir del precio y el IVA trasladado
    public double calcularTotal() {
        return precio + calcularIva();
    }

    // Presenta la información común a cualquier concepto.
    // Las clases derivadas sobrescriben este metodo para incorporar sus propios datos
    public void mostrarInformacion() {
        System.out.println(tipo + ": " + descripcion);
        System.out.println("Precio sin IVA: $" + precio);
        System.out.println("IVA trasladado: $" + calcularIva());
        System.out.println("Total con IVA: $" + calcularTotal());
    }
}