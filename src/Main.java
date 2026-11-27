/**
 * Clase Main
 * Programa principal de la Calculadora de Impuestos con herencia.
 * Crea objetos de las clases derivadas y verifica el funcionamiento
 * tanto de sus metodos propios como de los heredados de la clase base.
 * Autor: Susan Irene Pereyra Reyna
 */
public class Main {

    public static void main(String[] args) {

        // Instanciacion de objetos de las clases derivadas
        Producto celular = new Producto("Celular", 5000, 16, 2);
        ServicioProfesional consultoria = new ServicioProfesional("Consultoría contable", 10000, 16, 10);

        System.out.println("=== CALCULADORA DE IMPUESTOS ===");

        // Invocación del metodo sobrescrito en cada clase derivada
        celular.mostrarInformacion();
        consultoria.mostrarInformacion();

        // Verificacion de la herencia: calcularIva() no está definido en las
        // clases derivadas, sino que lo heredan de la clase base Concepto
        System.out.println("IVA del celular (heredado): $" + celular.calcularIva());
        System.out.println("IVA de la consultoría (heredado): $" + consultoria.calcularIva());
    }
}