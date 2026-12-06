# Despliegue en GitHub Pages

El workflow de `../.github/workflows/deploy-pages.yml` compila y publica el frontend al hacer push a `main` o al ejecutarlo manualmente desde GitHub Actions.

## Requisitos

GitHub Pages solo sirve archivos estáticos; no ejecuta el backend Spring Boot. Para que el catálogo funcione:

1. Despliega el backend en un servicio público con HTTPS.
2. En **Settings → Secrets and variables → Actions → Variables**, crea `VITE_API_URL` con la URL base de la API, por ejemplo `https://api.example.com/api`, sin barra final.
3. En el servicio del backend, configura `FRONTEND_ORIGIN` como `https://ana-morandeira.github.io` para permitir las peticiones CORS desde GitHub Pages.
4. En **Settings → Pages**, selecciona **GitHub Actions** como origen de despliegue.
5. Haz push a `main` o ejecuta manualmente el workflow. La página del proyecto estará en `https://ana-morandeira.github.io/tallerBrisa/`.

El workflow toma el nombre del repositorio para configurar la ruta base de Vite. En GitHub Pages se usa navegación con hash para que las rutas funcionen al recargar la página. En local se mantiene el enrutado normal del navegador y la API usa `http://localhost:8080/api`.

Si `VITE_API_URL` no está configurada, la página muestra un error explícito al intentar cargar el catálogo en lugar de enviar peticiones al `localhost` de cada visitante.
