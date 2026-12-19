# Testes Unitários dos Services

## Visão Geral

A camada de serviços é testada isoladamente utilizando JUnit 5 e Mockito.

As dependências de repositories são simuladas para isolar a lógica de negócio e verificar as interações sem a necessidade de um banco de dados.

## Classes de Teste

| Classe de Teste | Service | Cobertura |
|---|---|---|
| `CategoryServiceTest` | `CategoryService` | Criação, busca por ID, recurso inexistente, listagem e resultados vazios |
| `SupplierServiceTest` | `SupplierService` | Criação, busca por ID, recurso inexistente, listagem e resultados vazios |
| `ProductServiceTest` | `ProductService` | Criação, busca de categoria, categoria inexistente, busca por ID, recurso inexistente e listagem |
| `CustomerServiceTest` | `CustomerService` | Criação, codificação de senha, busca por ID, recurso inexistente e listagem |

## Cenários Testados

Os testes dos services cobrem:

- Criação bem-sucedida de recursos.
- Busca bem-sucedida por ID.
- Lançamento de `ResourceNotFoundException` quando o recurso solicitado não existe.
- Recuperação de todos os recursos.
- Tratamento de resultados vazios dos repositories.
- Verificação das interações entre services e repositories.

Cenários adicionais:

- **ProductService:** verifica que um produto não pode ser criado quando a categoria referenciada não existe e que o repository não é chamado para salvar o produto.
- **CustomerService:** verifica se a senha do cliente é codificada por meio do `PasswordEncoder` antes da persistência.

## Decisões Técnicas

- JUnit 5 é utilizado como framework de testes.
- Mockito isola os services de suas dependências de repositories.
- Os testes unitários não precisam de banco de dados ou contexto Spring.
- As interações com repositories são verificadas quando são relevantes para o comportamento testado.
- A codificação de senha é testada para garantir que senhas em texto puro não sejam enviadas diretamente para a persistência.

## Código-Fonte

- [CategoryServiceTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/service/CategoryServiceTest.java)
- [SupplierServiceTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/service/SupplierServiceTest.java)
- [ProductServiceTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/service/ProductServiceTest.java)
- [CustomerServiceTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/service/CustomerServiceTest.java)

**Observação:** As classes de teste estão vinculadas diretamente aos seus arquivos-fonte no repositório.