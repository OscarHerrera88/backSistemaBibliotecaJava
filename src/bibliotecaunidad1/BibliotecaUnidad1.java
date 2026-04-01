package bibliotecaunidad1;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class BibliotecaUnidad1 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        ArrayList<String> libros = new ArrayList<>();
        ArrayList<String> autores = new ArrayList<>();
        ArrayList<Integer> years = new ArrayList<>();

        ArrayList<String> usuarios = new ArrayList<>();
        ArrayList<String> documentos = new ArrayList<>();

        Stack<String> historial = new Stack<>();//creacion de pila 
        Queue<String> cola = new LinkedList<>();// creacion de cola para las peticiones de libros

        int opcion = -1;

        while (opcion != 0) {

            System.out.println("===\n BIENVENIDO A LA BIBLIOTECA EL CONOCIMIENTO===");
            System.out.println("Biblioteca desarrollada por Oscar Javier Herrera Calderon");
            System.out.println("1. Registrar Libro");
            System.out.println("2. Mostrar libros");
            System.out.println("3. Registrar usuarios");
            System.out.println("4. Mostrar usuarios");
            System.out.println("5. Solicitar prestamos");
            System.out.println("6. Atender prestamo");
            System.out.println("7. Ver historial");
            System.out.println("0. Salir");
            System.out.println("Seleccione una opcion para proceder:");

            try {
                opcion = Integer.parseInt(entrada.nextLine());

                switch (opcion) {
                    case 1:
                        String titulo;
                        String autor;
                        int year;

                        while (true) {
                            System.out.println("Titulo:");
                            titulo = entrada.nextLine();
                            if (!titulo.isBlank()) {
                                break;
                            }
                            System.out.println("No puede estar vacio");
                        }
                        while (true) {
                            System.out.println("Autor");
                            autor = entrada.nextLine();
                            if (!autor.isBlank()) {
                                break;
                            }
                            System.out.println("No puede estar vacio");
                        }

                        while (true) {
                            try {
                                System.out.println("Año");
                                year = Integer.parseInt(entrada.nextLine());
                                break;
                            } catch (Exception e) {
                                System.out.println("Dato invalido");
                            }
                        }
                        libros.add(titulo);
                        autores.add(autor);
                        years.add(year);

                        historial.push("Libro agregado con exito: " + titulo);
                        System.out.println("Libro registrado");
                        break;

                    case 2:
                        if (libros.isEmpty()) {
                            System.out.println("No hay libros");
                        } else {
                            for (int i = 0; i < libros.size(); i++) {
                                System.out.println((i + 1) + ". " + libros.get(i) + "-" + autores.get(i) + " " + years.get(i));

                            }
                        }
                        break;
                    case 3:
                        String nombre;
                        String doc;

                        while (true) {
                            System.out.println("Nombre de usuario: ");
                            nombre = entrada.nextLine();
                            if (!nombre.isBlank()) {
                                break;
                            }
                            System.out.println("No puede estar vacio");

                        }
                        while (true) {
                            System.out.println("Documentos: ");
                            doc = entrada.nextLine();
                            if (!doc.isBlank()) {
                                break;
                            }
                            System.out.println("No puede estar vacio");

                        }
                        usuarios.add(nombre);
                        documentos.add(doc);

                        historial.push("Usuario registrado: " + nombre);
                        System.out.println("Usuario registrado con exito");
                        break;
                    case 4:
                        if (usuarios.isEmpty()) {
                            System.out.println("No hay usuarios");
                        } else {
                            for (int i = 0; i < usuarios.size(); i++) {
                                System.out.println((i + 1) + ". " + usuarios.get(i) + "-" + documentos.get(i));
                            }
                        }
                        break;

                    case 5:
                        if (usuarios.isEmpty() || libros.isEmpty()) {
                            System.out.println("Debe haber usuarios y libros para poder prestar");
                        } else {
                            System.out.println("Documento usuario: ");
                            String docPrestamos = entrada.nextLine();

                            boolean existe = false;
                            String nombreUser = "";

                            for (int i = 0; i < documentos.size(); i++) {
                                if (documentos.get(i).equalsIgnoreCase(docPrestamos)) {
                                    existe = true;
                                    nombreUser = usuarios.get(i);
                                    break;
                                }
                            }
                            if (!existe) {
                                System.out.println("Usuario encontrado");
                            } else {
                                System.out.println("Titulo del libro");
                                String tituloPrestamo = entrada.nextLine();
                                historial.push("Solicitud: " + nombreUser + " pidio " + tituloPrestamo);
                                cola.add(nombreUser + " -" + tituloPrestamo);
                                System.out.println("Solicitud agregada con exito");
                            }
                        }
                        break;
                    case 6:
                        if (cola.isEmpty()) {
                            System.out.println("No hay prestamos registrados");
                        } else {
                            String atendido = cola.poll();
                            historial.push("prestamo atendido " + atendido);
                            System.out.println("Se atendio a: " + atendido);

                        }
                        break;
                    case 7:
                        if (historial.isEmpty()) {
                              
                                System.out.println("Sin historial");
                            }else{
                                    for(int i= historial.size()-1;i>=0;i--){
                                    System.out.println(historial.get(i));
                                    }
                                            
                
                        }break;
                    case 0:
                        System.out.println("Gracias por su visita, vuelva proto");
                break;
                
                default:
                    System.out.println("Opcion invalida");
                
                }
            } catch (Exception e) {
                System.out.println("Error en la entrada");
            }

        }

    }

}
