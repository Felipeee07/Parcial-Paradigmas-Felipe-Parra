package co.edu.poli.parcial.servicios;

import co.edu.poli.parcial.model.*;
import java.io.*;

/**
 * Implementación concreta de la interfaz {@link OperacionCrud} para gestionar
 * las operaciones CRUD sobre objetos de tipo {@link ProduccionAudiovisual}.
 * 
 * <p>Esta clase utiliza un arreglo estático de memoria como estructura de datos principal
 * (sin usar colecciones), cumpliendo con los requerimientos del proyecto.</p>
 * 
 * <p>Incluye métodos para crear, leer, actualizar, eliminar, listar y serializar
 * producciones audiovisuales en archivos binarios.</p>
 * 
 * @author Felipe Parra
 */
public class ImplOperacionCrud implements OperacionCrud {

    /** Arreglo estático que almacena las producciones audiovisuales */
    private ProduccionAudiovisual[] lista;

    /**
     * Constructor que inicializa la clase con un arreglo predefinido de producciones.
     * 
     * @param lista arreglo de objetos {@link ProduccionAudiovisual} donde se almacenarán los datos
     */
    public ImplOperacionCrud(ProduccionAudiovisual[] lista) {
        this.lista = lista;
    }

    /**
     * Crea una nueva producción audiovisual en la lista.
     * 
     * <p>Busca el primer espacio nulo en el arreglo y agrega el objeto.
     * Si el código ya existe o el arreglo está lleno, no se agrega.</p>
     * 
     * @param p objeto de tipo {@link ProduccionAudiovisual} a insertar
     * @return el objeto creado si fue exitoso, o {@code null} si no se pudo agregar
     */
    @Override
    public ProduccionAudiovisual create(ProduccionAudiovisual p) {
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] == null) {
                lista[i] = p;
                return p;
            }
            if (lista[i].getCodigo().equalsIgnoreCase(p.getCodigo())) {
                return null; // Código duplicado
            }
        }
        return null; // Sin espacio
    }

    /**
     * Busca una producción audiovisual por su código único.
     * 
     * @param codigo código de la producción a buscar
     * @return la producción encontrada, o {@code null} si no existe
     */
    @Override
    public ProduccionAudiovisual readPorCodigo(String codigo) {
        for (ProduccionAudiovisual p : lista) {
            if (p != null && p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    /**
     * Actualiza los datos de una producción existente, buscándola por su código.
     * 
     * @param codigo código de la producción a actualizar
     * @param nueva objeto {@link ProduccionAudiovisual} con los datos actualizados
     * @return el objeto actualizado, o {@code null} si no se encontró
     */
    @Override
    public ProduccionAudiovisual updatePorCodigo(String codigo, ProduccionAudiovisual nueva) {
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] != null && lista[i].getCodigo().equalsIgnoreCase(codigo)) {
                lista[i] = nueva;
                return nueva;
            }
        }
        return null;
    }

    /**
     * Elimina una producción audiovisual de la lista, buscándola por su código.
     * 
     * @param codigo código de la producción a eliminar
     * @return {@code true} si la eliminación fue exitosa, {@code false} en caso contrario
     */
    @Override
    public boolean deletePorCodigo(String codigo) {
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] != null && lista[i].getCodigo().equalsIgnoreCase(codigo)) {
                lista[i] = null;
                return true;
            }
        }
        return false;
    }

    /**
     * Devuelve el arreglo completo de producciones audiovisuales.
     * 
     * @return arreglo con las producciones almacenadas
     */
    @Override
    public ProduccionAudiovisual[] listar() {
        return lista;
    }

    /**
     * Serializa el arreglo de producciones audiovisuales y lo guarda en un archivo binario.
     * 
     * <p>El archivo generado se denomina {@code producciones.data}.</p>
     * 
     * @return {@code true} si la operación fue exitosa, {@code false} si ocurrió un error
     */
    @Override
    public boolean serializar() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("producciones.data"))) {
            oos.writeObject(lista);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Deserializa los datos almacenados previamente en el archivo {@code producciones.data}.
     * 
     * <p>Restaura el arreglo {@code lista} con los objetos previamente guardados.</p>
     * 
     * @return {@code true} si la operación fue exitosa, {@code false} si ocurrió un error
     */
    @Override
    public boolean deserializar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("producciones.data"))) {
            lista = (ProduccionAudiovisual[]) ois.readObject();
            return true;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
}
