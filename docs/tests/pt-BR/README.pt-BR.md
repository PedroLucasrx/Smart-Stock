# Documentação dos Testes

Este diretório reúne a documentação das suítes de testes automatizados do SmartStock.

A documentação está dividida em três áreas:

## Testes de Integração do Banco de Dados

Testes da camada de persistência utilizando PostgreSQL e Testcontainers, incluindo mapeamentos de entidades, relacionamentos, migrations e consultas personalizadas dos repositories.

- [Testes de Integração — Versão Inicial](database-integration-initial.pt-BR.md)
- [Testes de Integração — Versão Completa](database-integration-complete.pt-BR.md)

## Testes Unitários dos Services

Documentação dos testes unitários da camada de serviços, cobrindo lógica de negócio, interações com repositories, recuperação de recursos e codificação de senhas.

- [Testes Unitários dos Services](service-tests.pt-BR.md)

## Testes dos Controllers

Documentação dos testes dos controllers REST utilizando MockMvc, cobrindo respostas HTTP, comportamento dos endpoints e validação das requisições.

- [Testes dos Controllers](controller-tests.pt-BR.md)

## Execução dos Testes

A partir do diretório do backend, execute:

```bash
./mvnw clean verify
```

Para executar uma classe de teste específica:

```bash
./mvnw -Dtest=CategoryServiceTest test
```

Substitua `CategoryServiceTest` pelo nome da classe desejada.