
package com.mycompany.quiz;

/**
 *
 * @author  Griss
 */
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Quiz {

    //Nombre del archivo de destino
    private static final String ARCHIVO_PERSONAS = " personas.txt ";
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd  HH:mm");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Sistema de Registro de Vuelos Temporal ---");

        try {
            //Solicitar y validar datos
            String nombre = leerNoVacio(scanner, " Nombre completo: ");
            String id = leerNoVacio(scanner, " Identificacion (Numero de Cedula): ");
            int edad = leerEnteroPositivo(scanner, " Edad: ");
            String correo = leerEmailValido(scanner, " Correo electronico: ");
            String telefono = leerTelefonoValido(scanner, " Telefono (+8 digitos): ");

            
            String fechaRegistro = LocalDateTime.now().format(FORMATO_FECHA);
            String lineaRegistro = String.format("%s|%s|%d|%s|%s|%s",
                    nombre, id, edad, correo, telefono, fechaRegistro);

        
            guardarLinea(lineaRegistro);

            
            System.out.println("\n Registro guardado en " + ARCHIVO_PERSONAS);

        } catch (Exception e) {
            System.err.println("\n Error durante la ejecucion: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static String leerNoVacio(Scanner scanner, String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.err.println(" Error: Este campo no puede estar vacio.");
            }
        } while (input.isEmpty());
        return input;
    }

   
    private static int leerEnteroPositivo(Scanner scanner, String prompt) {
        int numero = 0;
        boolean valido = false;
        do {
            System.out.print(prompt);
            try {
               
                String input = scanner.nextLine().trim();
                numero = Integer.parseInt(input);
                if (numero > 0) {
                    valido = true;
                } else {
                    System.err.println(" Error: La edad debe ser un numero entero positivo.");
                }
            } catch (NumberFormatException e) {
                System.err.println(" Error: Entrada no valida. Por favor, ingrese un numero entero.");
            }
        } while (!valido);
        return numero;
    }

   
    private static String leerEmailValido(Scanner scanner, String prompt) {
        String email;
        do {
            System.out.print(prompt);
            email = scanner.nextLine().trim();
            if (!email.contains("@") || email.isEmpty()) {
                System.err.println(" Error: El correo debe contener el simbolo '@'.");
            }
        } while (!email.contains("@") || email.isEmpty());
        return email;
    }

   
    private static String leerTelefonoValido(Scanner scanner, String prompt) {
        String telefono;
       
        String regexTelefono = "\\d{8,}";
        do {
            System.out.print(prompt);
            telefono = scanner.nextLine().trim();
            if (!telefono.matches(regexTelefono)) {
                System.err.println(" Error: El telefono debe contener solo digitos y tener al menos 8 caracteres.");
            }
        } while (!telefono.matches(regexTelefono));
        return telefono;
    }

    
    private static void guardarLinea(String linea) {
        try (
            
            FileWriter fw = new FileWriter(ARCHIVO_PERSONAS, true);
            BufferedWriter bw = new BufferedWriter(fw)
        ) {
            bw.write(linea);
            bw.newLine();
        } catch (IOException e) {
            System.err.println(" Error al escribir en el archivo " + ARCHIVO_PERSONAS + ": " + e.getMessage());
        }
    }
}

