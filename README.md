# shared-utils (Repo A)

A small **library repo** that is meant to be installed into your local Maven repo and then consumed by another Spring Boot service.

## Build & install locally

```bash
mvn -DskipTests=true clean install
```

This installs:
- `com.example:shared-utils:0.0.1-SNAPSHOT`

Repo B (`consumer-service`) depends on this artifact.
