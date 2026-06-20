package br.com.cadastroclientes;

import br.com.cadastroclientes.model.Cliente;
import br.com.cadastroclientes.service.ClienteService;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final ClienteService CLIENTE_SERVICE = new ClienteService();

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opcao: ");
            executarOpcao(opcao);
        } while (opcao != 0);

        SCANNER.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=== Cadastro de Clientes ===");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Listar clientes");
        System.out.println("3 - Buscar cliente por ID");
        System.out.println("4 - Atualizar cliente");
        System.out.println("5 - Remover cliente");
        System.out.println("0 - Sair");
    }

    private static void executarOpcao(int opcao) {
        try {
            switch (opcao) {
                case 1 -> cadastrarCliente();
                case 2 -> listarClientes();
                case 3 -> buscarCliente();
                case 4 -> atualizarCliente();
                case 5 -> removerCliente();
                case 0 -> System.out.println("Sistema encerrado.");
                default -> System.out.println("Opcao invalida.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void cadastrarCliente() {
        String nome = lerTexto("Nome: ");
        String email = lerTexto("Email: ");
        String telefone = lerTexto("Telefone: ");
        Cliente cliente = CLIENTE_SERVICE.cadastrar(nome, email, telefone);
        System.out.println("Cliente cadastrado com ID " + cliente.getId() + ".");
    }

    private static void listarClientes() {
        List<Cliente> clientes = CLIENTE_SERVICE.listar();
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        clientes.forEach(System.out::println);
    }

    private static void buscarCliente() {
        int id = lerInteiro("ID do cliente: ");
        CLIENTE_SERVICE.buscarPorId(id)
                .ifPresentOrElse(System.out::println, () -> System.out.println("Cliente nao encontrado."));
    }

    private static void atualizarCliente() {
        int id = lerInteiro("ID do cliente: ");
        String nome = lerTexto("Novo nome: ");
        String email = lerTexto("Novo email: ");
        String telefone = lerTexto("Novo telefone: ");
        boolean atualizado = CLIENTE_SERVICE.atualizar(id, nome, email, telefone);
        System.out.println(atualizado ? "Cliente atualizado." : "Cliente nao encontrado.");
    }

    private static void removerCliente() {
        int id = lerInteiro("ID do cliente: ");
        boolean removido = CLIENTE_SERVICE.remover(id);
        System.out.println(removido ? "Cliente removido." : "Cliente nao encontrado.");
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return SCANNER.nextLine();
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(SCANNER.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }
}
