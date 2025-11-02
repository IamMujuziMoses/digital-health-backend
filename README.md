# Health API – Encounters & Observations

---

This project provides a minimal clinical data API structure around **Patients**, **Encounters**, and **Observations**.

It demonstrates:
- clean endpoint hierarchy
- patient-scoped encounters
- encounter-scoped observations

---

## How to run

### Requirements
- Java 17+
- Maven
- Default port: 8080 (Configurable)

### Commands

### First build the app with:

```bash
mvn clean install
```

### Then run the app with:

```bash
mvn clean spring-boot:run
```

App will start on `http://localhost:8080`

---

## How to use it

### Sample API flow

1) create patient
2) POST encounter under patient
3) POST observations under encounter

### Examples:

### create patient
```http
POST: /api/patients
BODY: (JSON raw)
{
  "identifier": "12345A",
  "givenName": "John",
  "familyName": "Doe",
  "birthDate": "1995-01-01",
  "gender": "male"
}


```

### create encounter
```http
POST: /api/patients/{patientId}/encounters
BODY: (JSON raw)
{
  "start": "2025-11-04T10:00:00",
  "end": "2025-11-04T10:30:00",
  "encounterClass": "outpatient"
}
```

### create encounter observation
```http
POST: /api/encounters/{encounterId}/observations
BODY: (JSON raw)
{
  "code":"BP",
  "timestamp":"2025-11-04T10:10:00",
  "value":"120/80",
  "unit":"mmHg"
}
```

---
## API Documentation (Swagger/OpenAPI)

This project exposes OpenAPI docs using springdoc-openapi. 
Once the app is running, you can browse the API docs here:

| Resource | URL |
|----------|-----|
|Swagger UI (Interactive docs)|http://localhost:8080/swagger-ui/index.html|
|Raw OpenAPI JSON|http://localhost:8080/v3/api-docs|


---

## Roadmap (possible future work)

- Pageable Results list
- Date-range filters
- Simple API-key header for basic Auth
---