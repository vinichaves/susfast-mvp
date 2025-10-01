# SUSFast – Triagem, Fila e Agendamento (MVP)

## Rodando
```bash
docker compose up --build
# Swagger: http://localhost:8080/swagger-ui.html
```

## Endpoints
- `POST /triage/tickets`
- `GET /triage/tickets/{id}`
- `GET /queue?facilityId=1&status=WAITING`
- `GET /schedules/availability?facilityId=1&from=2025-09-30T00:00:00&to=2025-10-03T23:59:59`
- `POST /appointments`

### Body exemplo: POST /appointments
```json
{
  "patientId": 1,
  "facilityId": 1,
  "professionalId": 1,
  "scheduleSlotId": 1,
  "triageTicketId": 1
}
```


## Records (histórico simplificado)
- `POST /records`
```json
{
  "patientId": 1,
  "appointmentId": 1,
  "type": "CONSULTA",
  "content": { "diagnosis": "Gripe", "prescription": "Hidratar-se" }
}
```
- `GET /records?patientId=1`

## Tratamento de erros
Respostas padronizadas com `ApiExceptionHandler`:
```json
{
  "timestamp": "...",
  "code": "invalid_argument",
  "message": "Patient not found"
}
```


## Autenticação (JWT)
Login em `/auth/login`:
```json
{ "username": "patient", "password": "123456" }
```
Usuários demo:
- patient (ROLE_PATIENT) — vinculado ao `patientId=1`
- pro (ROLE_PROFESSIONAL) — vinculado ao `professionalId=1`
- admin (ROLE_ADMIN)

Use o token Bearer no botão **Authorize** do Swagger.

### Regras de acesso
- PATIENT: cria triagem e agenda **apenas** para seu próprio `patientId`; lê seus `records`.
- PROFESSIONAL/ADMIN: acessam `/queue`, criam `/records`, consultam availability, etc.


## Paginação
Todas as listagens suportam `page` e `size` (padrão `page=0&size=20`):
- `/queue?facilityId=1&status=WAITING&page=0&size=10`
- `/schedules/availability?...&page=0&size=10`
- `/records?patientId=1&page=0&size=10`

## Logs de Triagem
O serviço de triagem registra os gatilhos que somaram pontos, ex.:
```
[TRIAGE] motivos='[dor torácica: +60] [falta de ar: +60]' score=120
```

## Postman Collection
Arquivo: `postman/SUSFast.postman_collection.json` (use variável `{{baseUrl}}` e `{{token}}`).


## Diagrama de Arquitetura
![Arquitetura](docs/architecture.png)
