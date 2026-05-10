package cuentas;

/**
 * Clase que representa una cuenta bancaria con operaciones básicas
 * de ingreso, retirada y consulta de saldo.
 *
 * @author Ana Francis Linares Ávila
 * @version 1.0
 * @since 2026
 * @see <a href="https://docs.oracle.com/en/java/">Java Documentation</a>
 */
public class CCuenta {

    private String nombre;
    private String cuenta;
    private double saldo;
    private double tipoInterés;

    /**
     * Constructor vacío de la clase CCuenta.
     */
    public CCuenta() {
    }

    /**
     * Constructor que inicializa los datos principales de una cuenta.
     *
     * @param nom nombre del titular de la cuenta
     * @param cue número de cuenta bancaria
     * @param sal saldo inicial de la cuenta
     * @param tipo tipo de interés aplicado a la cuenta
     */
    public CCuenta(String nom, String cue, double sal, double tipo) {
        this.nombre = nom;
        this.cuenta = cue;
        this.saldo = sal;
        this.tipoInterés = tipo;
    }

    /**
     * Devuelve el saldo actual de la cuenta.
     *
     * @return saldo actual de la cuenta
     */
    public double estado() {
        return saldo;
    }

    /**
     * Retira una cantidad de dinero de la cuenta si hay saldo suficiente.
     *
     * @param cantidad cantidad de dinero que se desea retirar
     */
    public void retirar(double cantidad) {
        try {
            System.out.println("Retiro en cuenta: " + cantidad);

            if (cantidad <= 0) {
                throw new Exception("No se puede retirar una cantidad negativa");
            }

            if (estado() < cantidad) {
                throw new Exception("No hay suficiente saldo");
            }

            saldo = saldo - cantidad;

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    /**
     * Ingresa una cantidad de dinero en la cuenta.
     *
     * @param cantidad cantidad de dinero que se desea ingresar
     */
    public void ingresar(double cantidad) {
        try {
            System.out.println("Ingreso en cuenta: " + cantidad);

            if (cantidad < 0) {
                throw new Exception("No se puede ingresar una cantidad negativa");
            }

            saldo = saldo + cantidad;

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    /**
     * Obtiene el nombre del titular.
     *
     * @return nombre del titular
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre del titular.
     *
     * @param nombre nuevo nombre del titular
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el número de cuenta.
     *
     * @return número de cuenta
     */
    public String getCuenta() {
        return cuenta;
    }

    /**
     * Modifica el número de cuenta.
     *
     * @param cuenta nuevo número de cuenta
     */
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    /**
     * Obtiene el saldo actual.
     *
     * @return saldo actual
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Modifica el saldo de la cuenta.
     *
     * @param saldo nuevo saldo
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     * Obtiene el tipo de interés.
     *
     * @return tipo de interés
     */
    public double getTipoInterés() {
        return tipoInterés;
    }

    /**
     * Modifica el tipo de interés.
     *
     * @param tipoInterés nuevo tipo de interés
     */
    public void setTipoInterés(double tipoInterés) {
        this.tipoInterés = tipoInterés;
    }
}