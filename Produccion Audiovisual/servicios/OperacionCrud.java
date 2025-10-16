package co.edu.poli.parcial.servicios;

import co.edu.poli.parcial.model.ProduccionAudiovisual;

/**
 * Interfaz que define las operaciones CRUD (Crear, Leer, Actualizar y Eliminar)
 * para objetos de tipo {@link ProduccionAudiovisual}.
 * 
 * <p>Esta interfaz permite la implementación de diferentes estrategias para la
 * gestión de producciones audiovisuales, garantizando una estructura uniforme
 * en las clases que la implementen.</p>
 * 
 * <p>También incluye métodos para serializar y deserializar los datos, 
 * permitiendo el almacenamiento y recuperación desde archivos.</p>
 * 
 * @author Felipe Parra

 */
public interface OperacionCrud {

    /**
     * Crea una nueva producción audiovisual y la agrega al conjunto de datos.
     * 
     * @param p objeto {@link ProduccionAudiovisual} a agregar
     * @return la producción creada, o {@code null} si no se pudo agregar
     */
    ProduccionAudiovisual create(ProduccionAudiovisual p);

    /**
     * Busca una producción audiovisual por su código único.
     * 
     * @param codigo código de la producción a buscar
     * @return el objeto {@link ProduccionAudiovisual} encontrado, o {@code null} si no existe
     */
    ProduccionAudiovisual readPorCodigo(String codigo);

    /**
     * Actualiza los datos de una producción audiovisual existente.
     * 
     * @param codigo código de la producción a actualizar
     * @param nueva objeto {@link ProduccionAudiovisual} con los datos actualizados
     * @return el objeto actualizado, o {@code null} si no se encontró la producción
     */
    ProduccionAudiovisual updatePorCodigo(String codigo, ProduccionAudiovisual nueva);

    /**
     * Elimina una producción audiovisual del conjunto de datos según su código.
     * 
     * @param codigo código de la producción a eliminar
     * @return {@code true} si se eliminó correctamente, {@code false} si no se encontró
     */
    boolean deletePorCodigo(String codigo);

    /**
     * Devuelve todas las producciones audiovisuales almacenadas.
     * 
     * @return arreglo de objetos {@link ProduccionAudiovisual}
     */
    ProduccionAudiovisual[] listar();

    /**
     * Serializa y guarda las producciones audiovisuales en un archivo binario.
     * 
     * @return {@code true} si la operación fue exitosa, {@code false} si ocurrió un error
     */
    boolean serializar();

    /**
     * Deserializa los datos previamente guardados en un archivo binario.
     * 
     * @return {@code true} si la operación fue exitosa, {@code false} si ocurrió un error
     */
    boolean deserializar();
}
