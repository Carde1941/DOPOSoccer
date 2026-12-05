package domain;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Guarda objetos en archivos y los vuelve a leer. La fachada la usa para las
 * partidas y para el progreso de los jugadores. Solo se puede usar dentro del
 * dominio.
 */
final class Archivo {

    private Archivo() {
    }

    /**
     * Guarda un objeto en un archivo.
     *
     * @param contenido lo que se va a guardar
     * @param archivo   dónde se guarda
     * @param error     el mensaje que se muestra si no se pudo guardar
     * @throws DOPOSoccerException si no se pudo escribir el archivo
     */
    static void escribir(Object contenido, File archivo, String error) throws DOPOSoccerException {
        try (FileOutputStream escritura = new FileOutputStream(archivo);
                ObjectOutputStream salida = new ObjectOutputStream(escritura)) {
            salida.writeObject(contenido);
        } catch (IOException e) {
            throw new DOPOSoccerException(error, e);
        }
    }

    /**
     * Lee lo que hay guardado en un archivo. Quien lo llama revisa si es lo que
     * esperaba.
     *
     * @param archivo el archivo que se va a leer
     * @param error   el mensaje que se muestra si no se pudo leer
     * @return lo que estaba guardado
     * @throws DOPOSoccerException si no se pudo leer el archivo
     */
    static Object leer(File archivo, String error) throws DOPOSoccerException {
        try (FileInputStream lectura = new FileInputStream(archivo);
                ObjectInputStream entrada = new ObjectInputStream(lectura)) {
            return entrada.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new DOPOSoccerException(error, e);
        }
    }
}
