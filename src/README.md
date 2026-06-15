# SSE Sensores - Monitoramento de Temperatura em Tempo Real

Aplicação Spring Boot que simula leituras de sensores de temperatura
(sala, server e externo) transmitindo os dados via Server-Sent Events (SSE)
para uma página que atualiza os valores em tempo real.

## Tecnologias

- Java 21
- Spring Boot 3.5.15
- Spring Web (MVC)
- SSE (SseEmitter)
- HTML, CSS e JavaScript

## Como executar

1. Clone o repositório.
2. Importe o projeto Maven na sua IDE.
3. Execute a aplicação:

   Apertar o botão de run para inicializar.

   ou


```bash
   ./mvnw spring-boot:run
```


4. Acesse no navegador:

http://localhost:8080/index.html