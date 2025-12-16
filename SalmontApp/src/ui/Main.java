package ui;

import data.gestorUnidades;
import java.util.ArrayList;
import model.unidadOperativa;
import model.centroCultivo;
import model.plantaProceso;
import model.persona;
import model.empleado;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        gestorUnidades gestor = new gestorUnidades();

        ArrayList<unidadOperativa> unidades = gestor.gestorU();

        for (unidadOperativa u : unidades) {
            if (u instanceof centroCultivo) {
                System.out.println("--Centro de cultivo--");
            } else if (u instanceof plantaProceso) {
                System.out.println("--Planta de proceso--");
            }
            u.mostrarResumen();
        }

        ArrayList<persona> entidades = gestor.gestorE();

        for (persona p : entidades) {
            if (p instanceof empleado) {
                System.out.println("Es un empleado");
            } else if (p instanceof persona) {
                System.out.println("Es un invitado");
            }
            p.mostrarResumen();
        }


        String opcion = JOptionPane.showInputDialog(
                "Seleccione entidad a crear:\n1 - Empleado\n2 - Invitado"
        );

        if (opcion != null) {

            if (opcion.equals("1")) {

                String nombre = JOptionPane.showInputDialog("Ingrese nombre del empleado:");
                String cargo = JOptionPane.showInputDialog("Ingrese cargo del empleado:");

                empleado emp = new empleado(nombre, cargo);

                JOptionPane.showMessageDialog(
                        null,
                        "Resumen del empleado:"
                );

                emp.mostrarResumen();

            } else if (opcion.equals("2")) {

                String nombre = JOptionPane.showInputDialog("Ingrese nombre del invitado:");

                persona per = new persona(nombre);

                JOptionPane.showMessageDialog(
                        null,
                        "Resumen del invitado:"
                );

                per.mostrarResumen();
            }
        }
    }
}

