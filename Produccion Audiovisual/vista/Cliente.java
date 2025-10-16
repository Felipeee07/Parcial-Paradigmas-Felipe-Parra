package co.edu.poli.parcial.vista;

import co.edu.poli.parcial.model.*;
import co.edu.poli.parcial.servicios.*;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Clase principal que representa el cliente de la aplicación.
 * Permite gestionar producciones audiovisuales (películas y series)
 * mediante operaciones CRUD y serialización.
 * 
 * @author Felipe Parra
 */
public class Cliente {

    /**
     * Método principal que inicia el programa.
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {

        // Director predefinido (no se crea desde el menú)
        Director director = new Director("D001", "Felipe Parra", "Colombia");

        // Arreglo estático de producciones
        ProduccionAudiovisual[] producciones = new ProduccionAudiovisual[10];

        // Implementación del CRUD
        ImplOperacionCrud crud = new ImplOperacionCrud(producciones);

        // Mostrar menú principal
        mostrarMenu(crud, director);
    }

    /**
     * Muestra el menú principal de operaciones CRUD.
     * 
     * @param crud objeto que implementa las operaciones CRUD
     * @param director objeto Director predefinido
     */
    public static void mostrarMenu(OperacionCrud crud, Director director) {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n===== MENÚ CRUD PRODUCCIONES =====");
            System.out.println("1. Crear producción");
            System.out.println("2. Leer producción por código");
            System.out.println("3. Listar todas las producciones");
            System.out.println("4. Actualizar producción");
            System.out.println("5. Eliminar producción");
            System.out.println("6. Serializar producciones");
            System.out.println("7. Deserializar producciones");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    crearProduccionInteractiva(crud, sc, director);
                    break;
                case 2:
                    System.out.print("Ingrese el código de la producción: ");
                    String codigo = sc.nextLine();
                    ProduccionAudiovisual pa = crud.readPorCodigo(codigo);
                    if (pa != null)
                        pa.mostrarInformacion();
                    else
                        System.out.println("No se encontró producción con ese código.");
                    break;
                case 3:
                    ProduccionAudiovisual[] lista = crud.listar();
                    System.out.println("\n=== LISTA DE PRODUCCIONES ===");
                    for (ProduccionAudiovisual p : lista) {
                        if (p != null) p.mostrarInformacion();
                    }
                    break;
                case 4:
                    actualizarProduccion(crud, sc);
                    break;
                case 5:
                    System.out.print("Ingrese el código de la producción a eliminar: ");
                    String codEli = sc.nextLine();
                    if (crud.deletePorCodigo(codEli))
                        System.out.println("Producción eliminada.");
                    else
                        System.out.println("No se encontró producción con ese código.");
                    break;
                case 6:
                    if (crud.serializar())
                        System.out.println("Producciones serializadas correctamente.");
                    else
                        System.out.println("Error al serializar producciones.");
                    break;
                case 7:
                    if (crud.deserializar())
                        System.out.println("Producciones deserializadas correctamente.");
                    else
                        System.out.println("Error al deserializar producciones.");
                    break;
                case 8:
                    salir = true;
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }

    /**
     * Permite crear una producción (película o serie) de manera interactiva.
     * 
     * @param crud objeto CRUD para gestionar producciones
     * @param sc scanner para la entrada del usuario
     * @param dir objeto Director asociado a la producción
     */
    public static void crearProduccionInteractiva(OperacionCrud crud, Scanner sc, Director dir) {
        try {
            System.out.println("\n=== CREAR PRODUCCIÓN ===");
            System.out.print("¿Qué tipo desea crear? (1. Película / 2. Serie): ");
            int tipo = sc.nextInt();
            sc.nextLine();

            System.out.print("Código: ");
            String codigo = sc.nextLine();

            System.out.print("Título: ");
            String titulo = sc.nextLine();

            System.out.print("Año de estreno: ");
            int anio = sc.nextInt();

            System.out.print("Duración en minutos: ");
            int duracion = sc.nextInt();
            sc.nextLine();

            ProduccionAudiovisual nueva = null;

            if (tipo == 1) {
                System.out.print("Género: ");
                String genero = sc.nextLine();
                nueva = new Pelicula(codigo, titulo, anio, duracion, dir, genero);
            } else if (tipo == 2) {
                System.out.print("Número de temporadas: ");
                int temporadas = sc.nextInt();
                nueva = new Serie(codigo, titulo, anio, duracion, dir, temporadas);
            } else {
                System.out.println("Tipo inválido.");
                return;
            }

            ProduccionAudiovisual creada = crud.create(nueva);
            if (creada != null)
                System.out.println("Producción creada exitosamente.");
            else
                System.out.println("Error al crear producción (sin espacio o código duplicado).");

        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida, verifique los datos numéricos.");
            sc.nextLine();
        }
    }

    /**
     * Permite actualizar una producción existente.
     * 
     * @param crud objeto CRUD que gestiona las producciones
     * @param sc scanner para leer los datos del usuario
     */
    public static void actualizarProduccion(OperacionCrud crud, Scanner sc) {
        System.out.print("\nIngrese el código de la producción a actualizar: ");
        String codigo = sc.nextLine();

        ProduccionAudiovisual existente = crud.readPorCodigo(codigo);
        if (existente != null) {
            System.out.println("Producción encontrada. Ingrese los nuevos valores.");

            System.out.print("Nuevo título: ");
            existente.setTitulo(sc.nextLine());

            System.out.print("Nueva duración (minutos): ");
            existente.setDuracionMin(sc.nextInt());
            sc.nextLine();

            crud.updatePorCodigo(codigo, existente);
            System.out.println("Producción actualizada correctamente.");
        } else {
            System.out.println("No se encontró producción con ese código.");
        }
    }
}
