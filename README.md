# Comment API

## Build & Run
```bash
./mvnw spring-boot:run
```

## Sample API usage

### Add a Comment
```bash
curl -X POST http://localhost:8080/comments      -H "Content-Type: application/json"      -d '{
         "issueId": "123e4567-e89b-12d3-a456-426614174000",
         "author": "john",
         "message": "Looks good"
     }'
```

### Get Comments by Issue
```bash
curl http://localhost:8080/comments?issueId=123e4567-e89b-12d3-a456-426614174000
```

### Get Comments by Author
```bash
curl http://localhost:8080/comments?author=john
```
