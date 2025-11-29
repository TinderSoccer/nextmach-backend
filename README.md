# NextMatch Backend

Servicio Spring Boot independiente para NextMatch.

## Requisitos
- Java 17+ (o usar el wrapper con Gradle).
- Variable de entorno `MONGODB_URI` apuntando a tu clúster de MongoDB.

## Ejecutar localmente
```bash
./gradlew bootRun
```
Esto expone la API en `http://localhost:8080` (o en el puerto definido en `PORT`).

## Variables de entorno
- `MONGODB_URI`: cadena de conexión a MongoDB (Atlas o local).
- `PORT` (opcional): puerto donde levantar el servicio (por defecto 8080).

## Endpoints
- `GET /api/teams` — lista todos los equipos (incluye equipos semilla "NEXTMATCH").
- `GET /api/teams/my` — requiere autenticación; lista los equipos del usuario actual.
- `POST /api/teams` — crea un equipo para el usuario autenticado.
- `POST /api/players` — crea un jugador asociado a un equipo.

El seeding de equipos de demostración ocurre automáticamente al arrancar el backend si no existen.
