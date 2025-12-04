# JMX Demo with Spring Boot

Small Spring Boot 4 sample that exposes a custom MBean and a Micrometer counter. Each call to `GET /hello` increments both metrics so you can watch them in JConsole or any JMX client.

## What’s here?
- `AppMetrics` registered as `com.example.demo:type=ApplesAndOranges`
- RMI-based JMX connector on port `9999`
- Micrometer `hello_requests_total` counter
- Actuator on the classpath (health, metrics, etc.)

## Prerequisites
- JDK 17+
- Docker (for containerized runs)
- Maven Wrapper is included; you don’t need a local Maven install

## Run locally (no Docker)
1) Start the app  
```bash
./mvnw spring-boot:run
```
2) Call the sample endpoint to generate metrics: `http://localhost:8080/hello`  
3) Stop with `Ctrl+C`.

Build a runnable jar instead:  
```bash
./mvnw -DskipTests package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

## Run with Docker Compose
Build and start:
```bash
docker compose build
docker compose up -d
```
Ports:
- App: `localhost:8080`
- JMX RMI: `localhost:9999`

Tail logs: `docker compose logs -f demo`  
Stop: `docker compose down`

## Run with plain Docker
```bash
docker build -t demo:latest .
docker run --rm -p 8080:8080 -p 9999:9999 demo:latest
```

## Using JConsole
1) Ensure the app is running (locally or via Docker with port 9999 published).  
2) Launch JConsole (bundled with the JDK):  
```bash
jconsole
```
3) In **Remote Process**, enter the service URL:  
```
service:jmx:rmi:///jndi/rmi://localhost:9999/jmxrmi
```
4) Connect, then open the **MBeans** tab → `com.example.demo` → `ApplesAndOranges` to watch `RequestCount` as you hit `/hello`.

If you’re running inside a different host/network, replace `localhost` with the reachable host name or IP that maps to port 9999.

## Endpoints to try
- `GET /hello` — increments the Micrometer counter and the custom MBean count.
- Actuator (standard Spring Boot exposure): e.g., `/actuator/health`

## Notes
- The RMI connector binds to `0.0.0.0:9999` (see `JmxConfig`), so the port must be published when containerized.
- If you change the project version, update the jar name in `Dockerfile` or keep the existing naming scheme.
