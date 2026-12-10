# pipeline

Tiny Spring Boot todo app used to practise CI/CD: GitHub Actions, Docker, and later Bitbucket Pipelines and AWS.

## API

- `POST /todos` with `{"title": "Buy milk"}` creates a todo (201, or 400 for a bad title)
- `GET /todos` lists todos
- `PUT /todos/{id}/done` marks a todo as done (404 for an unknown id)
- `GET /health` returns `{"status":"UP"}`

A simple web page is served at `/`.

## Run it in the cloud (GitHub Codespaces)

1. On GitHub: **Code** > **Codespaces** > **Create codespace on main**.
2. In the terminal: `mvn spring-boot:run`
3. Open the forwarded port 8080 (the **Ports** tab, or the popup that appears).

## Tests

All building and testing runs in CI (see `.github/workflows/ci.yml`).
