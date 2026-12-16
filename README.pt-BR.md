[English](README.md) | **Português (Brasil)**

# SmartStock

**Sistema de Gerenciamento de Estoque para E-commerce**

## Sobre o projeto

O SmartStock é um sistema full stack de gerenciamento de estoque desenvolvido para operações de comércio eletrônico.

O projeto tem como objetivo oferecer uma solução centralizada para o gerenciamento de produtos, fornecedores, clientes, operações de estoque e pedidos.

## Problema

O gerenciamento de estoque em ambientes de e-commerce exige controle preciso das quantidades disponíveis e confiabilidade no processamento dos dados.

Registros inconsistentes, operações duplicadas e informações incorretas sobre a disponibilidade de produtos podem comprometer o processamento de pedidos.

O SmartStock busca solucionar esses desafios por meio de operações estruturadas de gerenciamento de estoque e regras de negócio confiáveis.

## Tecnologias

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Desenvolvimento do backend |
| Spring Boot | Framework do backend |
| Maven | Gerenciamento de dependências e build |
| Angular | Desenvolvimento do frontend |
| TypeScript | Linguagem de programação do frontend |
| SCSS | Estilização da interface |

## Estrutura do projeto

```text
Smart-Stock/
├── backend/
├── frontend/
├── .editorconfig
├── .gitignore
├── LICENSE
├── README.md
└── README.pt-BR.md
```

## Como executar

### Pré-requisitos

- Java 21 ou superior
- Node.js
- npm

### Clonar o repositório

```bash
git clone https://github.com/PedroLucasrx/Smart-Stock.git
cd Smart-Stock
```

### Backend

```bash
cd backend
./mvnw spring-boot:run
```

### Frontend

Em outro terminal:

```bash
cd frontend
npm install
npm start
```

Acesse o frontend em:

http://localhost:4200

## Variáveis de ambiente

[Exemplo das variaveis de ambiente](.env.example)

## Como executar os testes

As instruções para execução dos testes serão adicionadas conforme a implementação da suíte de testes.

## Status do projeto

**Configuração inicial e estrutura do projeto.**

## Autor

Pedro Lucas Rocha dos Santos

[GitHub](https://github.com/PedroLucasrx) · [LinkedIn](https://www.linkedin.com/in/pedrolucasrx/)

---

## Licença

Este projeto está licenciado sob a licença MIT.

Consulte o arquivo [LICENSE](LICENSE) para mais detalhes.