package cuentas;

/**
 * Clase principal del proyecto Deposito.
 * Permite crear una cuenta y realizar operaciones básicas.
 *
 * @author Ana Francis Linares Ávila
 * @version 1.0
 * @since 2026
 * @see CCuenta
 */
public class Main {

    /**
     * Método principal del programa.
     *
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {

        CCuenta cuenta1;
        double saldoActual;

        cuenta1 = new CCuenta("Antonio López", "1000-2365-85-1230456789", 2500, 0);

        saldoActual = cuenta1.estado();
        System.out.println("El saldo inicial de la cuenta es " + saldoActual);

        operaciones(cuenta1);

        saldoActual = cuenta1.estado();
        System.out.println("El saldo final de la cuenta es " + saldoActual);;
    }

    /**
     * Realiza las operaciones de retirada e ingreso sobre una cuenta.
     *
     * @param cuenta1 cuenta sobre la que se realizan las operaciones
     */
    public static void operaciones(CCuenta cuenta1) {
        cuenta1.retirar(2300);
        cuenta1.ingresar(685);
    }
}