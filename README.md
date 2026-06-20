# Cadastro de Clientes Console

Aplicação de terminal para manter um cadastro simples de clientes em memória.

## Tecnologias

- Java 17
- `ArrayList` para armazenamento dos dados

## Funcionalidades

- Cadastrar cliente
- Listar todos os clientes
- Buscar cliente por ID
- Atualizar cliente
- Remover cliente
- Validar campos obrigatórios e IDs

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

É necessário ter o JDK 17 ou uma versão mais recente instalado.

Compile os arquivos:

```bash
javac -encoding UTF-8 -d out src/br/com/cadastroclientes/Main.java src/br/com/cadastroclientes/model/Cliente.java src/br/com/cadastroclientes/service/ClienteService.java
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

Exemplo de busca:

```text
Escolha uma opção: 3
ID do cliente: 1
Cliente{id=1, nome='Maria Silva', email='maria@example.com', telefone='11999999999'}
```

Exemplo de atualização:

```text
Escolha uma opção: 4
ID do cliente: 1
Novo nome: Maria Souza
Novo email: maria.souza@example.com
Novo telefone: 11988888888
Cliente atualizado.
```

Os dados ficam disponíveis apenas durante a execução do programa.
