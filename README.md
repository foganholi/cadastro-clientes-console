# Cadastro de Clientes Console

Aplicação de terminal para manter um cadastro simples de clientes em memória.

## Tecnologias

- Java 17
- `ArrayList` para armazenamento dos dados

## Estrutura

```text
src/br/com/cadastroclientes/
├── Main.java
├── model/
│   └── Cliente.java
└── service/
    └── ClienteService.java
```

## Como executar

Compile os arquivos:

```bash
javac -d out src/br/com/cadastroclientes/Main.java src/br/com/cadastroclientes/model/Cliente.java src/br/com/cadastroclientes/service/ClienteService.java
```

Execute a aplicação:

```bash
java -cp out br.com.cadastroclientes.Main
```

## Exemplo de uso

```text
1 - Cadastrar cliente
2 - Listar clientes
3 - Buscar cliente por ID
4 - Atualizar cliente
5 - Remover cliente
0 - Sair

Escolha uma opção: 1
Nome: Maria Silva
Email: maria@example.com
Telefone: 11999999999
Cliente cadastrado com ID 1.
```

Os dados ficam disponíveis apenas durante a execução do programa.

