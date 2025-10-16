package co.edu.poli.parcial.servicios;

import co.edu.poli.parcial.model.ProduccionAudiovisual;
import java.io.*;

/**
 * Clase auxiliar que maneja la serialización y deserialización de los objetos
 * {@link ProduccionAudiovisual} hacia y desde un archivo binario.
 * 
 * <p>Esta clase utiliza métodos estáticos para facilitar su uso sin necesidad de crear instancias.</p>
 * 
 * <p>El archivo generado se denomina {@code producciones.data} y se almacena en el directorio raíz del proyecto.</p>
 * 
 * @author Felipe Parra
 */
public class OperacionArchivo {

    /** Nombre del archivo donde se almacenan los datos serializados */
    private static final String ARCHIVO = "producciones.data";

    /**
     * Serializa un arreglo de objetos {@link ProduccionAudiovisual} y los guarda en un archivo binario.
     * 
     * <p>Si el archivo ya existe, su contenido será sobrescrito.</p>
     * 
     * @param producciones arreglo de producciones audiovisuales a serializar
     * @return {@code true} si la operación fue exitosa, {@code false} si ocurrió un error
     */
    public static boolean serializar(ProduccionAudiovisual[] producciones) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(producciones);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Deserializa los datos del archivo binario {@code producciones.data} y los carga en memoria.
     * 
     * <p>Si el archivo no existe o ocurre un error de lectura, se retorna {@code null}.</p>
     * 
     * @return un arreglo de {@link ProduccionAudiovisual} si la operación fue exitosa, o {@code null} si falló
     */
    public static ProduccionAudiovisual[] deserializar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            return (ProduccionAudiovisual[]) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
