API de Gerenciamento de Produtos

API REST desenvolvida em Spring Boot para controle de produtos.

Tecnologias

* Java 17
* Spring Boot
* Spring Data JPA
* H2 Database

Estrutura do projeto

* models → entidades JPA
* repositories → acesso ao banco de dados
* services → regras de negócio
* controllers → endpoints REST

Endpoints

* POST /produtos
* GET /produtos
* GET /produtos/{id}
* PUT /produtos/{id}
* DELETE /produtos/{id}

Como testar

Os endpoints podem ser testados utilizando:

Postman
ou
Swagger: http://localhost:8080/swagger-ui/index.html
