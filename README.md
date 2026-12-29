# bucket4j-redis-example

A small Spring Boot demo showing how to rate-limit requests with [Bucket4j](https://bucket4j.com/) backed by Redis (via Lettuce). Buckets live in Redis, so limits are shared across app instances.

## How it works

- Requests to `/rates/**` need an `x-api-key` header.
- The key is looked up in Redis to find the client's plan (seeded on startup): `F-1` = FREE (5 tokens, +2/min), `C-1` = CLASSIC (10 tokens, +2/5s), `P-1` = PREMIUM (100 tokens, +2/s).
- Each API key gets its own token bucket in Redis. Responses include `x-rate-limit-remaining`, or `429` with `x-rate-limit-retry-after-seconds` when the bucket is empty.
- `GET /rates/current` is the sample endpoint (returns a random rate);
- Swagger UI is at `http://localhost:8080/swagger-ui/index.html`.

## Run it

```bash
docker compose up -d          # Redis + Redis Insight (port 5540)
./mvnw spring-boot:run
```

Try it:

```bash
curl -i -H 'x-api-key: C-1' http://localhost:8080/rates/current
```
