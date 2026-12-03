# BE-SP-001 Support API

Spring Boot 3 + Java 17 + MySQL.

## Run
1. MySQL-də `database/schema.sql` faylını işlət.
2. `src/main/resources/application.properties` içində username/password yaz.
3. `mvn spring-boot:run`

## Endpoints
### POST /api/support/contact
```json
{
  "firstName": "Fidan",
  "lastName": "Azizova",
  "email": "fidan@example.com",
  "phoneCountryCode": "+994",
  "phoneNumber": "501234567",
  "message": "This is a test message longer than 20 chars"
}
```
201:
```json
{ "success": true, "message": "Your message has been sent successfully",
  "data": { "id": 4, "created_at": "2026-12-03T11:30:00" } }
```
Xəta (400): `{ "success": false, "message": "Invalid email format" }`

### GET /api/support/faqs
order_number-ə görə artan sıra ilə FAQ-lar.

## Postman test siyahısı
- Uğurlu göndəriş (201)
- firstName boş / lastName boş (400)
- email yanlış: `abc` (400)
- phoneCountryCode boş (400)
- phoneNumber boş və `12ab34` (400)
- message boş və qısa (400)
- GET /api/support/faqs (200)
