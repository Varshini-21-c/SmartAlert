# SmartAlert

React (JavaScript, Vite) and Spring Boot (Java 21). The starter page checks the API connection. It does not store data or send alerts. No database account is needed yet.

## Local development

Use Node 22.16+ and JDK 21. From the repository root, use separate terminals.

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
2. After merging, connect this repository to Render as a Blueprint using render.yaml. Confirm the free plan and set FRONTEND_ORIGIN to the Pages origin. Keep automatic deploys off. Check /api/health on the generated Render URL.
3. In GitHub Settings → Secrets and variables → Actions add repository variables API_URL (Render HTTPS origin, no trailing slash), PAGES_PROJECT (project name) and CLOUDFLARE_ACCOUNT_ID.
4. Add repository secrets RENDER_DEPLOY_HOOK (full Render hook URL including key) and CLOUDFLARE_API_TOKEN (Pages edit permission scoped to the account). Never commit credentials.
5. Set repository variable DEPLOY_ENABLED to true last. Run SmartAlert manually on main or merge a PR. Each release deploys the tested commit to Render, waits for its revision, then uploads the built frontend to Pages. Open the Pages URL and check for Connected. Free instances can take time to wake up.

If the API check fails the frontend stays on its previous version. If Pages fails the API may already be updated. For rollback revert the change via a PR and let the pipeline redeploy. Set DEPLOY_ENABLED to false to pause future releases. Check provider quotas before enabling. No paid plan is required by the configuration.
