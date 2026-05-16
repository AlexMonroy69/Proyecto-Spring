package co.edu.cesde.services.impl;

import co.edu.cesde.exceptions.ClienteNoEncontradoException;
import co.edu.cesde.models.Cliente;
import co.edu.cesde.services.IClientesService;

import java.util.List;

public class ClientesServiceImpl implements IClientesService {

    private final AlmacenVentas almacenVentas;


    public ClientesServiceImpl(AlmacenVentas almacenVentas) {
        this.almacenVentas = almacenVentas;
    }

    @Override
    public void registrarCliente(Cliente cliente) {
        if (cliente==null) {
            throw new ClienteNoEncontradoException("El cliente no se encontró");
        }
        almacenVentas.getClientes().add(cliente);

        if (cliente.getIdCliente() <= 0) {
            throw new ClienteNoEncontradoException("El nombre del cliente debe ser un número positivo");
        }
    }

    @Override
    public List<Cliente> listarClientes() {
        return almacenVentas.getClientes();
    }

    @Override
    public Cliente getCliente(int idCliente) {
        for (Cliente cliente : almacenVentas.getClientes()) {
            if (cliente.getIdCliente() == idCliente) {
                return cliente;
            }
        }
        throw new ClienteNoEncontradoException(idCliente);
    }
}

