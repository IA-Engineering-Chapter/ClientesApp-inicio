# Instrucciones para GitHub Copilot - ClientesApp

## Contexto
- Microservicio Spring Boot 3.3 con Java 17 y arquitectura hexagonal.
- Paquetes: domain (sin Spring), application/service, infrastructure/adapter, infrastructure/config.
- Base H2 en memoria: tabla clientes (schema.sql) con 4 clientes de prueba (data.sql).
- Nombres de negocio en espanol (Cliente, registrar); sufijos tecnicos en ingles (UseCase, Port).

## Reglas de seguridad
- Usa siempre consultas parametrizadas (JdbcTemplate con ?); nunca concatenes entrada del 
  usuario en el SQL.
- Usa las columnas de schema.sql y el RowMapper MAPPER: Cliente es un record,
  BeanPropertyRowMapper no puede crearlo.
- Valida toda entrada externa: @Valid en el body y @NotBlank o @Size en cada @RequestParam.
- Nunca registres en logs correos ni otros datos personales: solo ids.
- Los errores salen como ProblemDetail desde GlobalExceptionHandler, sin stack trace.
- No escribas secretos en el codigo ni en application.yml.
- No agregues dependencias sin indicar version y motivo.

## Estilo
- Records para DTO y modelos; validacion de invariantes en el constructor.
- Un caso de uso por interfaz en domain/port/in; el controller solo usa esas interfaces.
- Cada caso de uso con una prueba unitaria sin contexto de Spring.
