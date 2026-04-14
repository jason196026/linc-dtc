# AGENTS.md - linc-dtc

## Build Commands

```bash
# Backend (Maven)
mvn clean package -DskipTests
# Or use: bin\run.bat, bin\package.bat, bin\clean.bat

# Frontend (npm)
cd linc-dtc-ui
npm install
npm run dev      # Dev server on http://localhost:80
npm run build:prod
npm run build:stage
```

## Monorepo Structure

| Module | Purpose |
|--------|----------|
| `linc-dtc-admin` | Boot entry point |
| `linc-dtc-framework` | Web, security, async |
| `linc-dtc-system` | Business logic |
| `linc-dtc-quartz` | Scheduler |
| `linc-dtc-generator` | Code generation |
| `linc-dtc-common` | Utils |
| `linc-dtc-ui` | Vue 2 frontend |

## Prerequisites

- **JDK 17+** required
- **MySQL** database required (import `sql/ry_20260321.sql` and `sql/quartz.sql`)
- Configure DB credentials in `linc-dtc-admin/src/main/resources/application.yml`
- Redis required for session/JWT

## Key Files

- Backend entry: `linc-dtc-admin/src/main/java/com/linc/dtc/RuoYiApplication.java`
- Frontend config: `linc-dtc-ui/vue.config.js`
- API docs (Swagger): `http://localhost:8080/swagger-ui.html` (when running)

## Default Login

- Username: admin
- Password: admin123