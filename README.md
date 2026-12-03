# Support API (BE-SP-001)

Support səhifəsi üçün backend: əlaqə formu mesajlarının verilənlər bazasına saxlanılması və FAQ siyahısının qaytarılması.

## Texnologiyalar

- Java 17
- Spring Boot 3.2
- Spring Data JPA
- MySQL
- Maven

## Layihənin strukturu

```
src/main/java/com/example/supportapi
├── controller   -> SupportController (endpointlər)
├── service      -> ContactService (validasiya + saxlama), FaqService
├── repository   -> ContactMessageRepository, FaqRepository
├── entity       -> ContactMessage, Faq
├── dto          -> request/response sinifləri
├── exception    -> BadRequestException, GlobalExceptionHandler
└── config       -> CorsConfig
database/schema.sql  -> cədvəllər və test datası
```

## İşə salmaq

1. MySQL-in qurulu və işlək olduğundan əmin ol.
2. `database/schema.sql` faylını MySQL Workbench-də işlət. Bu, `support_db` bazasını, cədvəlləri və test datasını yaradır.
3. `src/main/resources/application.properties` faylında MySQL istifadəçi adını və parolunu yaz:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=YOUR_PASSWORD
   ```
4. Layihəni işə sal:
   ```bash
   mvn spring-boot:run
   ```
5. Server `http://localhost:8080` ünvanında açılır.

## Verilənlər bazası

### contact_messages

| Sütun | Tip | Qeyd |
|---|---|---|
| id | INT | PRIMARY KEY, AUTO INCREMENT |
| first_name | VARCHAR(100) | NOT NULL |
| last_name | VARCHAR(100) | NOT NULL |
| email | VARCHAR(255) | NOT NULL |
| phone_country_code | VARCHAR(10) | NOT NULL, məs. `+994` |
| phone_number | VARCHAR(20) | NOT NULL |
| message | TEXT | NOT NULL |
| is_read | BOOLEAN | DEFAULT FALSE (admin paneli üçün) |
| created_at | DATETIME | NOT NULL |

Cədvələ 3 test qeydi əlavə olunub (`schema.sql` içində).

### faqs

| Sütun | Tip |
|---|---|
| id | INT, PRIMARY KEY, AUTO INCREMENT |
| question | TEXT |
| answer | TEXT |
| order_number | INT |

> FAQ endpointi BE-009-da artıq varsa, `faqs` cədvəlini yaratma, `Faq`, `FaqRepository`, `FaqService` siniflərini və controller-dəki `/faqs` metodunu sil, mövcud endpointi istifadə et.

## Endpointlər

### 1. POST /api/support/contact

Əlaqə formunu göndərir və `contact_messages` cədvəlinə yeni qeyd əlavə edir.

**Request body:**

```json
{
  "firstName": "Fidan",
  "lastName": "Azizova",
  "email": "fidan@example.com",
  "phoneCountryCode": "+994",
  "phoneNumber": "501234567",
  "message": "Hello, I need help with my account please."
}
```

**Uğurlu response (201):**

```json
{
  "success": true,
  "message": "Your message has been sent successfully",
  "data": {
    "id": 4,
    "created_at": "2026-12-03T11:30:00"
  }
}
```

**Validasiya xətaları (400):**

| Şərt | Mesaj |
|---|---|
| firstName boşdur | First name is required |
| lastName boşdur | Last name is required |
| email formatı yanlışdır | Invalid email format |
| phoneCountryCode boşdur | Phone country code is required |
| phoneNumber boşdur | Phone number is required |
| phoneNumber yalnız rəqəm deyil | Phone number must contain only digits |
| message boşdur | Message is required |
| message 20 simvoldan qısadır | Message must be at least 20 characters |

Xəta response nümunəsi:

```json
{
  "success": false,
  "message": "Invalid email format"
}
```

Validasiyalar yuxarıdakı sıra ilə yoxlanılır, ilk tapılan xəta qaytarılır.

### 2. GET /api/support/faqs

Bütün FAQ-ları `order_number`-ə görə artan sıra ilə qaytarır.

**Response (200):**

```json
{
  "success": true,
  "message": "FAQs fetched successfully",
  "data": [
    {
      "id": 1,
      "question": "How do I create an account?",
      "answer": "Click Sign Up and fill in the form.",
      "order_number": 1
    }
  ]
}
```

## CORS

`/api/**` üçün `http://localhost:3000` və `http://localhost:5173` ünvanlarına icazə verilib (GET, POST, OPTIONS). Frontend başqa portda işləyirsə, `CorsConfig.java` faylında dəyiş.

## Postman ilə test

| # | Test | Gözlənilən |
|---|---|---|
| 1 | Bütün sahələr düzgün | 201 |
| 2 | firstName boş | 400 First name is required |
| 3 | lastName boş | 400 Last name is required |
| 4 | email: `abc` | 400 Invalid email format |
| 5 | phoneCountryCode boş | 400 Phone country code is required |
| 6 | phoneNumber boş | 400 Phone number is required |
| 7 | phoneNumber: `12ab34` | 400 Phone number must contain only digits |
| 8 | message boş | 400 Message is required |
| 9 | message: `Short text` | 400 Message must be at least 20 characters |
| 10 | GET /api/support/faqs | 200, order_number artan sırada |

Hər testin screenshot-ını Discord-da paylaş.

## Git-ə push

```bash
git init
git add .
git commit -m "BE-SP-001: support contact endpoint and faqs"
git branch -M main
git remote add origin <repo-url>
git push -u origin main
```
