/**
 * Clase ServicioProfesional (clase derivada de Concepto)
 * Representa un servicio profesional que, además del IVA trasladado,
 * está sujeto a una retención de ISR que se resta del total.
 * Hereda los atributos y métodos de Concepto e incorpora la tasa de
 * retención y los métodos necesarios para su cálculo.
 * Autor: Susan Irene Pereyra Reyna
 */
public class ServicioProfesional extends Concepto {

    // Atributo exclusivo de la clase derivada
    private double tasaRetencion;   // en porcentaje, por ejemplo 10

    // Constructor: invoca al constructor de la clase base mediante super
    // y posteriormente asigna el atributo propio
    public ServicioProfesional(String descripcion, double precio, double tasaIva, double tasaRetencion) {
        super(descripcion, "Servicio", precio, tasaIva);
        this.tasaRetencion = tasaRetencion;
    }

    // Metodo exclusivo: determina el monto de la retención de ISR
    public double calcularRetencion() {
        return precio * tasaRetencion / 100;
    }

    // Metodo exclusivo: determina el total a pagar, es decir,
    // el total con IVA menos la retención.
    // Reutiliza el metodo calcularTotal(), heredado de Concepto
    public double calcularTotalAPagar() {
        return calcularTotal() - calcularRetencion();
    }

    // Metodo sobrescrito: presenta la información de la clase base
    // y complementa con la retención y el total a pagar
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Retención ISR: -$" + calcularRetencion());
        System.out.println("Total a pagar: $" + calcularTotalAPagar());
        System.out.println("---------------------------");
    }
}