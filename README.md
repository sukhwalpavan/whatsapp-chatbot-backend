# WhatsApp Chatbot Backend

This is a simple WhatsApp chatbot backend simulation built using Java and Spring Boot.

## Features
- REST API endpoint: /webhook
- Accepts JSON input
- Replies:
  - Hi → Hello
  - Bye → Goodbye
- Logs all incoming messages

## How to Run
1. Clone the repo
2. Run using:
   mvn spring-boot:run

## API

POST http://localhost:8080/webhook

### Request
{
  "sender": "999",
  "message": "Hi"
}

### Response
{
  "reply": "Hello"
}
