# Spring Security: Multiple AuthenticationProviders + JWT (Fixed Version)

## Run
```bash
mvn spring-boot:run
```

## Test Login (CustomUserAuthenticationProvider)
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"alice","password":"password"}'
```

## Test Protected Endpoint (JWT Provider)
```bash
curl http://localhost:8080/api/hello -H "Authorization: Bearer <JWT>"
```

Demo users:
- alice / password (ROLE_USER)
- admin / password (ROLE_ADMIN)
