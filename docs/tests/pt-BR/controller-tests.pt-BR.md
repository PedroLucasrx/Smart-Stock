# Testes dos Controllers

## Visão Geral

Os controllers REST são testados utilizando `@WebMvcTest` do Spring Boot, MockMvc, JUnit 5 e Mockito.

Os testes validam o comportamento HTTP independentemente das camadas de serviço e banco de dados.

## Classes de Teste

| Classe de Teste | Controller | Rota Base |
|---|---|---|
| `CategoryControllerTest` | `CategoryController` | `/api/categories` |
| `SupplierControllerTest` | `SupplierController` | `/api/suppliers` |
| `ProductControllerTest` | `ProductController` | `/api/products` |
| `CustomerControllerTest` | `CustomerController` | `/api/customers` |

## Cobertura dos Testes

Cada controller possui quatro testes que cobrem os principais comportamentos dos endpoints:

- Criação bem-sucedida de recurso (`POST`), retornando HTTP 201.
- Busca bem-sucedida por ID (`GET`), retornando HTTP 200.
- Listagem bem-sucedida de recursos (`GET`), retornando HTTP 200.
- Tratamento de requisição inválida, retornando HTTP 400.

Os testes também verificam os payloads das respostas e a validação das requisições, quando aplicável.

## Decisões Técnicas

- `@WebMvcTest` carrega os componentes MVC necessários para testar o controller selecionado.
- MockMvc simula requisições HTTP sem iniciar um servidor web real.
- Mockito isola os controllers ao substituir suas dependências de serviço por mocks.
- `@MockitoBean` disponibiliza os services simulados no contexto de teste do Spring.
- A validação das requisições é exercitada pelo fluxo real de processamento de requisições MVC.

## Código-Fonte

- [CategoryControllerTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/controller/CategoryControllerTest.java)
- [SupplierControllerTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/controller/SupplierControllerTest.java)
- [ProductControllerTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/controller/ProductControllerTest.java)
- [CustomerControllerTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/controller/CustomerControllerTest.java)

**Observação:** Cada classe de teste dos controllers contém atualmente quatro casos de teste.