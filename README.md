# Payment project (Spring Boot)

Минимальное веб-приложение на Spring Boot, которое показывает форму оплаты, создаёт платёж через внешний API `createPayment` и редиректит пользователя на `redirectUrl` из ответа.

## Run

1) Вставьте свой URL и токен в `src/main/resources/application.yml`:
```yaml
payment:
  api:
    url: copy your url
    bearer-token: copy your token
