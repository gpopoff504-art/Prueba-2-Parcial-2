/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prueba.pkg2.parcial.pkg2;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author gpopo
 */
public class Prueba2Parcial2 {

    static void mostrarMenu() {
        System.out.println("\nGESTOR DE TAREAS");
        System.out.println("===================");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Mostrar tareas");
        System.out.println("3. Completar tarea");
        System.out.println("4. Salir");
        System.out.print("Selecciona una opcion: ");
    }

    static void agregarTarea(String tarea) throws IOException {
        FileWriter fw = new FileWriter("tareas.txt", true);
        fw.write("PENDIENTE|" + tarea + "\n");
        fw.close();
        System.out.println("✓ Tarea agregada: " + tarea);
    }

    static void mostrarTareas() throws IOException {
        File archivo = new File("tareas.txt");
        if (!archivo.exists()) {
            System.out.println("No hay tareas.");
            return;
        }
        FileReader fr = new FileReader(archivo);
        System.out.println("\nLISTA DE TAREAS");
        System.out.println("===================");
        int caracter;
        String linea = "";
        int numero = 1;
        while ((caracter = fr.read()) != -1) {
            char c = (char) caracter;
            if (c == '\n') {
                if (!linea.isEmpty()) {
                    String[] p = linea.split("\\|", 2);
                    String marca = p[0].equals("COMPLETADA") ? "[✓]" : "[ ]";
                    System.out.println(numero + ". " + marca + " " + p[1]);
                    numero++;
                    linea = "";
                }
            } else {
                linea += c;
            }
        }
        fr.close();
    }

    static void completarTarea(int numero) throws IOException {
        File archivo = new File("tareas.txt");
        if (!archivo.exists()) {
            System.out.println("No hay tareas.");
            return;
        }
        FileReader fr = new FileReader(archivo);
        String contenido = "";
        int caracter;
        while ((caracter = fr.read()) != -1) {
            contenido += (char) caracter;
        }
        fr.close();
        String[] lineas = contenido.split("\n");
        if (numero < 1 || numero > lineas.length) {
            System.out.println("Numero invalido.");
            return;
        }
        String[] p = lineas[numero - 1].split("\\|", 2);
        lineas[numero - 1] = "COMPLETADA|" + p[1];
        FileWriter fw = new FileWriter("tareas.txt", false);
        for (String l : lineas) {
            if (!l.isEmpty()) fw.write(l + "\n");
        }
        fw.close();
        System.out.println("✓ Tarea #" + numero + " completada: " + p[1]);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            mostrarMenu();
            int opcion = sc.nextInt();
            sc.nextLine();
            try {
                switch (opcion) {
                    case 1:
                        System.out.print("Ingresa la nueva tarea: ");
                        agregarTarea(sc.nextLine());
                        break;
                    case 2:
                        mostrarTareas();
                        break;
                    case 3:
                        System.out.print("Numero de tarea a completar: ");
                        completarTarea(sc.nextInt());
                        break;
                    case 4:
                        System.out.println("Hasta luego!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Opcion no valida.");
                }
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
