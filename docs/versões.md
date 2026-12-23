
## V 0.0
### Estrutura inicial do projeto

## V 0.1
### Configuração do Maven do backend concluída e compilação funcionando corretamente
### Criação dos arquivos de versionamento

## V 0.2
### Docker Compose com banco de dados
### Criação dos arquivos `.env` e `.env.example`

## V 0.3
### Adição da dependencia do Flyway
### Configuração do Flyway para versionamento e evolução do esquema do banco de dados
### Criação da migration V1 com as 8 tabelas iniciais, relacionamentos e restrições de integridade
### Criação de classes vazias para as 8 tabelas iniciais
### Teste para verificar se as entidades criadas correspondem exatamente ao esquema criado pelo PostgreSQL.

## V 0.4
### Adição das dependências do Testcontainers
### Criação de teste de integração utilizando PostgreSQL em container temporário
### Validação da execução das migrations do Flyway e criação das oito tabelas
### Verificação da inicialização do contexto Spring com PostgreSQL

## V 0.4.2
### Criação da documentação do modelo de entidades e relacionamentos
### Documentação das decisões de modelagem sobre preços, quantidades e relacionamento produto-fornecedor
### Inclusão da declaração de uso de IA na documentação

## V 0.5
### Implementação das oito entidades JPA correspondentes às tabelas do banco de dados
### Mapeamento dos relacionamentos entre as entidades
### Implementação dos oito repositories utilizando Spring Data JPA
### Validação dos mapeamentos e repositories com testes de build

## V 1.0
### Implementação dos endpoints REST de criação, consulta por ID e listagem para Category, Supplier, Product e Customer
### Criação de DTOs de requisição e resposta para transferência de dados entre as camadas da aplicação
### Implementação da validação dos dados de entrada utilizando Jakarta Bean Validation
### Implementação do tratamento global de exceções com respostas HTTP padronizadas
### Configuração do BCrypt para codificação das senhas dos clientes antes da persistência
### Implementação dos testes unitários dos quatro services utilizando JUnit 5 e Mockito
### Implementação dos testes dos controllers utilizando MockMvc
### Expansão dos testes de integração para validar a persistência das entidades, relacionamentos JPA e métodos personalizados dos repositories
### Criação da documentação das suítes de testes em português e inglês

## V 1.1
### Inicialização do projeto frontend utilizando Angular com arquitetura Standalone
### Configuração do ambiente de desenvolvimento com Node.js 20 e Angular CLI 17
### Implementação da rota inicial `/products` com redirecionamento automático da rota raiz
### Criação do componente de produtos (`ProductsComponent`)
### Criação da interface TypeScript `Product` para representação dos dados retornados pela API
### Configuração do HttpClient para comunicação com o backend
### Implementação do `ProductService` com métodos para listagem e consulta de produtos por ID
### Configuração dos ambientes de desenvolvimento e produção para centralização da URL da API
### Integração do frontend Angular com os endpoints REST de produtos do backend
### Implementação da listagem de produtos com dados obtidos diretamente da API
### Configuração global de CORS no backend para permitir requisições originadas do frontend Angular
### Validação da comunicação entre frontend e backend por meio de requisições HTTP

## V 1.2
### Implementação dos estados de carregamento, erro e lista vazia na tela de produtos
### Validação da exibição de produtos cadastrados no PostgreSQL por meio da integração entre Angular e API REST
