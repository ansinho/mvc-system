# Estudos de Arquitetura com Java e Spring Boot

## Visão Geral

Este projeto tem como objetivo estudar, aplicar e consolidar boas práticas de **arquitetura de software** utilizando **Java** e **Spring Boot**. O foco principal está na construção de aplicações backend bem estruturadas, escaláveis, testáveis e alinhadas com padrões amplamente adotados no mercado.

O repositório serve como base de aprendizado contínuo, explorando conceitos arquiteturais, organização de código, tratamento de exceções, validações, DTOs, paginação, e boas práticas de desenvolvimento em APIs REST.

---

## Objetivos do Projeto

* Aplicar princípios de **Clean Architecture** e/ou **Arquitetura em Camadas**
* Separar responsabilidades de forma clara (Controller, Service, Domain, Infrastructure)
* Padronizar respostas de API (DTOs de request/response)
* Implementar validações com **Bean Validation**
* Centralizar tratamento de exceções
* Trabalhar com paginação e mapeamento de entidades
* Facilitar manutenção, evolução e testes da aplicação

---

## Tecnologias Utilizadas

* **Java 17+**
* **Spring Boot**
* Spring Web (REST APIs)
* Spring Validation
* Spring Data JPA
* Hibernate
* Maven
* Banco de dados relacional (H2, PostgreSQL ou outro conforme ambiente)

---

## Estrutura do Projeto

A estrutura segue uma organização modular e orientada à responsabilidade:

```
com.anderson.mvc_system
│
├── modules
│   ├── company
│   │   ├── controller
│   │   ├── service
│   │   ├── domain
│   │   ├── repository
│   │   └── dto
│   │
│   └── shared
│       ├── dto
│       ├── exceptions
│       └── utils
│
└── config
```

### Principais Camadas

* **Controller**: Responsável por expor os endpoints REST
* **Service**: Contém regras de negócio
* **Domain**: Entidades e regras centrais do domínio
* **Repository**: Acesso a dados
* **DTOs**: Isolam a API do domínio interno
* **Shared**: Componentes reutilizáveis (exceções, respostas padrão, utilitários)

---

## Padronização de Respostas

O projeto utiliza DTOs específicos para respostas de API, incluindo paginação:

* `PageResponseDTO<T>` para respostas paginadas
* DTOs dedicados para criação, atualização e leitura de dados

Isso garante consistência, clareza e desacoplamento entre API e domínio.

---

## Validações

As validações são feitas com **Bean Validation**, utilizando anotações como:

* `@NotNull`
* `@NotBlank`
* `@Size`
* Validações customizadas (ex: CNPJ)

As mensagens de erro são tratadas de forma centralizada e retornadas de maneira padronizada.

---

## Tratamento de Exceções

O projeto adota um **Global Exception Handler** para:

* Capturar exceções de validação
* Tratar erros de negócio
* Retornar respostas claras e consistentes

Exemplo de retorno:

```json
{
  "timestamp": "2025-01-01T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "messages": ["CNPJ inválido"]
}
```

---

## Documentação da API

A aplicação conta com **documentação completa via Swagger / OpenAPI**, facilitando o entendimento, consumo e teste dos endpoints.

### Swagger UI

Após subir a aplicação, a documentação interativa pode ser acessada em:

```
http://localhost:8080/swagger-ui/index.html
```

Por meio dessa interface é possível:

* Visualizar todos os endpoints disponíveis
* Entender contratos de request e response
* Testar as rotas diretamente pelo navegador

### Documentação OpenAPI (YAML)

Além do Swagger UI, o projeto mantém a **documentação detalhada em formato YAML**, localizada em:

```
src/main/resources/api
```

Esse arquivo descreve de forma explícita:

* Rotas
* Parâmetros
* Payloads
* Códigos de resposta
* Estruturas de erro

Essa abordagem garante que a API esteja **bem documentada**, versionável e alinhada com boas práticas profissionais.

---

## Boas Práticas Aplicadas

* Separação de responsabilidades
* DTOs para comunicação externa
* Uso de `record` para objetos imutáveis
* Tratamento centralizado de erros
* Código orientado a domínio
* Facilmente testável e extensível

---

## Como Executar o Projeto

```bash
# Clonar o repositório
git clone <url-do-repositorio>

# Entrar no diretório
cd mvc_system

# Executar a aplicação
./mvnw spring-boot:run
```

A aplicação estará disponível em:

```
http://localhost:8080
```

---

## Próximos Passos

* Implementação de testes unitários e de integração
* Documentação com Swagger / OpenAPI
* Autenticação e autorização (Spring Security)
* Evolução da arquitetura para cenários mais complexos

---

## Autor

**Anderson**
Desenvolvedor de Software

Projeto criado para fins de estudo e evolução contínua em arquitetura backend com Java e Spring Boot.
