package Problematica;

import Problematica.Estacion.Estacion;
import Problematica.MetodoPago.PagoEfectivo;
import Problematica.Prestamo.Prestamo;
import Problematica.TarifasVehiculos.TarifaBicicleta;
import Problematica.Usuario.Usuario;
import Problematica.Vehiculos.Bicicleta;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Usuario u1 = new Usuario("U1", "Carlos", "carlos@mail.com", "12345");
        Estacion est1 = new Estacion("E1", "Centro", 10);
        Bicicleta bici = new Bicicleta("B1", true);

        est1.agregarTransporte(bici);

        Prestamo p1 = new Prestamo("PR1", u1, bici, est1, est1, new TarifaBicicleta());
        p1.finalizar(30, new PagoEfectivo());

        // 🔎 Mostrar la información del préstamo
        System.out.println("Usuario: " + p1.getUsuario().getNombre());
        System.out.println("Transporte: " + p1.getTransporte().getTipo() + " (ID: " + p1.getTransporte().getIdTransporte()+ ")");
        System.out.println("Duración: " + p1.getDuracionMinutos() + " minutos");
        System.out.println("Costo: $" + p1.getCosto());
    }
}

