
import clases.CuentaBancaria;
import clases.Persona;

public class Aplicacion {
    public static void main(String[] args) {
        Persona p1 = new Persona("Ángeles", 30);
        Persona p2 = new Persona("Luis", 45);
        Persona p3 = new Persona("Camila", 27);

        CuentaBancaria c1 = new CuentaBancaria(1000.0, p1);
        CuentaBancaria c2 = new CuentaBancaria(500.0, p2);
        CuentaBancaria c3 = new CuentaBancaria(750.0, p3);

        c1.depositar(200.0);
        c2.retirar(100.0);
        c3.retirar(800.0); // Fondos insuficientes

        System.out.println("Saldos actualizados:");
        c1.despliegaInformacion();
        c2.despliegaInformacion();
        c3.despliegaInformacion();

        System.out.println("Todas las cuentas:");
        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}

