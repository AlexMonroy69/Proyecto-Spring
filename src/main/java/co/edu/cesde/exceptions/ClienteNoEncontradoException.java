package co.edu.cesde.exceptions;

public class ClienteNoEncontradoException extends RuntimeException {

    public ClienteNoEncontradoException(int id) {

        super("Cliente no encontrado con id: " + id);
    }
    public ClienteNoEncontradoException() {
        super("Cliente no encontrado");
    }
    public ClienteNoEncontradoException(String message) {
        super(message);
    }
}
