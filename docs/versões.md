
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
