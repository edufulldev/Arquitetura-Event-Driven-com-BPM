Loan Approval System

Sistema backend desenvolvido com Java e Spring Boot simulando um fluxo de aprovação de empréstimos utilizando arquitetura orientada a eventos e BPM.

A aplicação integra:

API REST com autenticação JWT
Apache Kafka para mensageria
Apache Camel para integração de sistemas
Camunda BPM para orquestração de workflows
PostgreSQL para persistência de dados

🚀 Tecnologias
Java 21
Spring Boot 3
Spring Security + JWT
PostgreSQL
Apache Kafka
Apache Camel
Camunda BPM
Swagger/OpenAPI

Fluxo
Cliente cria solicitação de empréstimo via API REST
Evento é publicado no Kafka
Apache Camel consome o evento
Camunda inicia o workflow BPM
Processo realiza aprovação automática ou análise manual

Swagger
http://localhost:8089/swagger-ui/index.html

OBS: usei docker compose para subir a infraestrutura como: 
PostgreSQL
Kafka
Zookeeper
Kafdrop
