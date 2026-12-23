# SmartAlert

React (JavaScript, Vite) and Spring Boot (Java 21). The starter page checks the API and its migrated database schema. No alert records are created.

## Local development

Use Node 22.16+, JDK 21 and Docker Compose. From the repository root start PostgreSQL with `docker compose up -d postgres`. Set these variables in the backend terminal (PowerShell shown), then use separate terminals for the API and frontend.

```powershell
$env:SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/smartalert"
$env:SPRING_DATASOURCE_USERNAME="postgres"
$env:SPRING_DATASOURCE_PASSWORD="local-only"
```

Tests use in-memory H2 when these variables are absent. CI uses a disposable PostgreSQL instance. Never run tests with deployed credentials. Flyway records versions in public.flyway_schema_history. Add new numbered SQL files under src/main/resources/db/migration and never edit applied migrations. V1 reserves the smartalert schema for future tables.

Complete every section of the PR template. Explain any inapplicable items and include actual verification results.

```sh
cd Backend/SmartAlert/SmartAlert
./mvnw spring-boot:run
```

On Windows use ` .\mvnw.cmd spring-boot:run`. Check http://localhost:8080/api/health.

```sh
cd Frontend
npm ci
npm run dev
```

Open http://localhost:5173. For another port set FRONTEND_ORIGIN on the server. For another API set VITE_API_URL in Frontend/.env.local. Use exact origins without trailing slashes. Vite variables are public.

## Team workflow

Branch from main, push your feature branch and open a pull request to main. Request a teammate review. Run npm run lint, npm test and npm run build in Frontend and ./mvnw verify in the backend. GitHub Actions also checks npm advisories and starts the Docker image to verify health and CORS. Where supported, require frontend and backend checks and one review in repository rules. Dependabot checks weekly.

## Connect one shared environment

1. Create a Cloudflare Pages Direct Upload project with main as production branch. Record its actual HTTPS pages.dev origin.
2. On the existing Render service set FRONTEND_ORIGIN to the Pages origin and the three datasource variables above using the direct Neon endpoint, database and credentials. Use `jdbc:postgresql://HOST/DATABASE?sslmode=verify-full&sslfactory=org.postgresql.ssl.DefaultJavaSSLFactory`. Keep credentials in Render only. Keep automatic deploys off. For a fresh service use render.yaml. Verify /api/health reports database UP after deployment.
3. In GitHub Settings ??? Secrets and variables ??? Actions add repository variables API_URL (Render HTTPS origin, no trailing slash), PAGES_PROJECT (project name) and CLOUDFLARE_ACCOUNT_ID.
4. Add repository secrets RENDER_DEPLOY_HOOK (full Render hook URL including key) and CLOUDFLARE_API_TOKEN (Pages edit permission scoped to the account). Never commit credentials.
5. Set repository variable DEPLOY_ENABLED to true last. Run SmartAlert manually on main or merge a PR. Each release deploys the tested commit to Render, waits for its revision, then uploads the built frontend to Pages. Open the Pages URL and check for Connected. Free instances can take time to wake up.

If the API check fails the frontend stays on its previous version. If Pages fails the API may already be updated. For rollback revert the change via a PR and let the pipeline redeploy. Set DEPLOY_ENABLED to false to pause future releases. Check provider quotas before enabling. No paid plan is required by the configuration.
