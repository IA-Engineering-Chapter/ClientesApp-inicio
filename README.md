# ClientesApp - proyecto inicial

Caso practico **ClientesApp**: registro, consulta y busqueda de clientes con una base H2 en memoria.
La busqueda por nombre se implementa siguiendo los pasos de la hoja de ruta.

## Requisitos

- wsl --install
- dism.exe /online /enable-feature /featurename:Microsoft-Windows-Subsystem-Linux /all /norestart
- dism.exe /online /enable-feature /featurename:VirtualMachinePlatform /all /norestart
- wsl --update
- wsl --shutdown
- wsl -l -v
- wsl -d Ubuntu
- adduser femero1978
- usermod -aG sudo fmr
- printf '[user]\ndefault=femero1978\n' >> /etc/wsl.conf
- Exit
- wsl --terminate Ubuntu
- wsl -d Ubuntu
- curl -I https://github.com
- sudo apt update && sudo apt upgrade -y
- sudo apt install -y build-essential git curl unzip zip jq
- curl -s "https://get.sdkman.io" | bash
- source ~/.sdkman/bin/sdkman-init.sh 
- sdk version
- sdk install java 21-tem
- sdk install maven
- sdk default maven 3.10.1
- sdk list java | grep -E "tem\s" | head -20
- sudo apt update
- sudo apt install -y gh
- git config --global user.name "Tu Nombre"
- git config --global user.email "tu_correo"
- git config --global init.defaultBranch main
- gh auth login
- mkdir -p ~/projects && cd ~/projects
- sudo tee /etc/wsl.conf <<'EOF'
[boot]
systemd=true

[user]
default=femero1978

[interop]
appendWindowsPath = false
EOF
- wsl --terminate Ubuntu 
- wsl -d Ubuntu
- sudo apt install -y podman
- podman run --rm hello-world
- systemctl --user enable --now podman.socket
- echo 'export DOCKER_HOST=unix://$XDG_RUNTIME_DIR/podman/podman.sock' >> ~/.bashrc
- source ~/.bashrc
- echo $DOCKER_HOST
- mvn quarkus:dev
- sudo apt install -y podman-compose
- podman login docker.io
- set -a; source .env; set +a

## Arrancar

Descomprime el proyecto en una ruta sin tildes ni enies (por ejemplo `C:\cursos\clientes-app`): con
tildes, `mvn spring-boot:run` falla con *Could not find or load main class*.

```bash
mvn spring-boot:run
```

- `GET http://localhost:8080/actuator/health` -> `200` con `{ "status": "UP" }`
- `GET http://localhost:8080/api/clientes/1` -> `200` con Ana Rojas
- `GET http://localhost:8080/api/clientes?nombre=ana` -> `200` con los clientes que coinciden
- Consola H2: `http://localhost:8080/h2-console` con JDBC URL `jdbc:h2:mem:clientes`, usuario `sa`
  y clave vacia. La tabla `CLIENTES` trae 4 filas de `data.sql`.
- Detener: `Ctrl+C` en la terminal, o `POST http://localhost:8080/actuator/shutdown` -> `200`.

Pruebas: `mvn test`.

## Que trae

```
com.nttdata.clientes
|-- ClientesApplication.java
|-- domain                       (sin Spring)
|   |-- model        Cliente (record; valida en el constructor)
|   |-- exception    ClienteInvalidoException, ClienteNoEncontradoException
|   `-- port
|       |-- in       RegistrarClienteUseCase, ConsultarClienteUseCase, BuscarClientesUseCase
|       `-- out      ClienteRepositoryPort
|-- application/service          ClienteService (implementa los casos de uso)
`-- infrastructure
    |-- adapter/in/rest          ClienteController, GlobalExceptionHandler, dto/, mapper/
   |-- adapter/out/persistence  JdbcClienteRepository
    `-- config                   BeanConfig
```

| Archivo | Contenido |
|---|---|
| `src/main/resources/schema.sql` | Tabla `clientes`: id, nombre, email (unico), ciudad |
| `src/main/resources/data.sql` | 4 clientes de prueba |
| `src/main/resources/application.yml` | H2 en memoria y consola en `/h2-console` |
| `.github/copilot-instructions.md` | Contexto y estilo para Copilot; las reglas de seguridad se agregan en el paso 3 |
| `ClientesApp.postman_collection.json` | 9 peticiones de Postman con pruebas automaticas (ver *Probar con Postman*) |

## Hoja de ruta

| Paso | Que se hace | Con que | Archivos |
|---|---|---|---|
| Prep. | Abrir esta carpeta, arrancar y ver la base en la consola H2 | VS Code, terminal y navegador | ninguno |
| 1 | Entender el proyecto y lo que falta | Chat en modo Ask con `#codebase` | ninguno |
| 2 | Explicar las validaciones de `Cliente` | Chat en modo Ask con `#selection` | ninguno |
| 3 | Implementar `buscarPorNombre` con SQL seguro y fijar las reglas | Inline Chat (Ctrl+I) | `JdbcClienteRepository.java`, `.github/copilot-instructions.md` |
| 4 | Exponer la busqueda: `GET /api/clientes?nombre=` | Chat en modo Agent | `BuscarClientesUseCase.java` (nuevo), `ClienteService.java`, `ClienteController.java` |
| 5 | Generar y ejecutar pruebas | Chat en modo Agent y vista Testing | `JdbcClienteRepositoryTest.java` (nuevo) |

Al terminar, ejecuta las pruebas con `mvn test`.

## Probar con Postman

La coleccion incluye peticiones para comprobar el registro, la consulta y la busqueda.

1. Arranca la aplicacion: `mvn spring-boot:run` (espera *Started ClientesApplication*).
2. Postman > **Import** > selecciona `ClientesApp.postman_collection.json` (esta en la raiz de
   este proyecto). Aparece la coleccion **ClientesApp** con 9 peticiones.
3. La variable `baseUrl` ya vale `http://localhost:8080` (coleccion > pestana *Variables*). Si
   arrancaste en otro puerto, cambiala ahi.
4. Abre una peticion y pulsa **Send**. Cada una trae pruebas automaticas: la pestana
   *Test Results* muestra si el status y el cuerpo son los esperados.
5. Para ejecutarlas todas: clic derecho en la coleccion > **Run collection** > *Run ClientesApp*.
6. Para repetir la 05 (registrar), reinicia la app: la base H2 vuelve a los 4 clientes de
   `data.sql` y el nuevo cliente vuelve a ser el id 5.

Tambien puedes copiar cada URL en una peticion nueva de Postman (o las GET en el navegador):

| # | Metodo | URL | Body | Respuesta esperada | Funciona |
|---|---|---|---|---|---|
| 00 | GET | `http://localhost:8080/actuator/health` | - | `200` `{"status":"UP"}` | desde el inicio |
| 01 | GET | `http://localhost:8080/api/clientes/1` | - | `200` `{"id":1,"nombre":"Ana Rojas","email":"ana.rojas@correo.com","ciudad":"Lima"}` | desde el inicio |
| 02 | GET | `http://localhost:8080/api/clientes?nombre=ana` | - | `200` Ana Rojas (id 1) y Mariana Soto (id 3) | implementado |
| 03 | GET | `http://localhost:8080/api/clientes?nombre=' OR 1=1 --` | - | `200` `[]`: el texto se compara como dato, no como SQL | implementado |
| 04 | GET | `http://localhost:8080/api/clientes?nombre=a` | - | `400` `"title": "Parametro invalido"` (minimo 2 caracteres) | implementado |
| 05 | POST | `http://localhost:8080/api/clientes` | JSON A | `201` id 5 y header `Location: /api/clientes/5` | desde el inicio |
| 06 | POST | `http://localhost:8080/api/clientes` | JSON B | `400` `"title": "Datos invalidos"` | desde el inicio |
| 07 | POST | `http://localhost:8080/api/clientes` | JSON C | `409` `"title": "Email ya registrado"` | desde el inicio |
| 08 | GET | `http://localhost:8080/api/clientes/99` | - | `404` `"title": "Cliente no encontrado"` | desde el inicio |

Bodies (pestana Body > raw > JSON; la coleccion ya los trae):

```json
// JSON A - cliente nuevo
{ "nombre": "Sofia Vega", "email": "sofia.vega@correo.com", "ciudad": "Lima" }

// JSON B - nombre vacio y email sin formato
{ "nombre": "", "email": "no-es-correo", "ciudad": "Lima" }

// JSON C - email que ya existe en data.sql
{ "nombre": "Ana R.", "email": "ana.rojas@correo.com", "ciudad": "Lima" }
```

Si las peticiones 02, 03 y 04 responden `405 Method Not Allowed`, reinicia la aplicacion para
que cargue los cambios (`Ctrl+C` y `mvn spring-boot:run`).
