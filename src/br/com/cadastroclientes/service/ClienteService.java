package br.com.cadastroclientes.service;

import br.com.cadastroclientes.model.Cliente;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClienteService {
    private final List<Cliente> clientes = new ArrayList<>();
    private int proximoId = 1;

    public Cliente cadastrar(String nome, String email, String telefone) {
        validarCampos(nome, email, telefone);
        Cliente cliente = new Cliente(proximoId++, nome.trim(), email.trim(), telefone.trim());
        clientes.add(cliente);
        return cliente;
    }

    public List<Cliente> listar() {
        return List.copyOf(clientes);
    }

    public Optional<Cliente> buscarPorId(int id) {
        validarId(id);
        return clientes.stream()
                .filter(cliente -> cliente.getId() == id)
                .findFirst();
    }

    public boolean atualizar(int id, String nome, String email, String telefone) {
        validarId(id);
        validarCampos(nome, email, telefone);
        Optional<Cliente> clienteEncontrado = buscarPorId(id);

        if (clienteEncontrado.isEmpty()) {
            return false;
        }

        Cliente cliente = clienteEncontrado.get();
        cliente.setNome(nome.trim());
        cliente.setEmail(email.trim());
        cliente.setTelefone(telefone.trim());
        return true;
    }

    public boolean remover(int id) {
        validarId(id);
        return clientes.removeIf(cliente -> cliente.getId() == id);
    }

    private void validarCampos(String nome, String email, String telefone) {
        if (campoVazio(nome) || campoVazio(email) || campoVazio(telefone)) {
            throw new IllegalArgumentException("Nome, email e telefone sao obrigatorios.");
        }
    }

    private boolean campoVazio(String valor) {
        return valor == null || valor.isBlank();
    }

    private void validarId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("O ID deve ser maior que zero.");
        }
    }
}
