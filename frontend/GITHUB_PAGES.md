# Despliegue en GitHub Pages

El workflow de `../.github/workflows/deploy.yml` compila y publica el frontend al hacer push a `main` o al ejecutarlo manualmente desde GitHub Actions.

## Requisitos

GitHub Pages solo sirve archivos estáticos; no ejecuta el backend Spring Boot. Para que el catálogo funcione:

1. En Render, crea un Blueprint seleccionando este repositorio. El archivo raíz `render.yaml` configura el backend como servicio web Docker con HTTPS.
2. En **Settings → Secrets and variables → Actions → Variables**, crea `VITE_API_URL` con la URL base de la API, por ejemplo `https://api.example.com/api`, sin barra final.
3. `render.yaml` configura `FRONTEND_ORIGIN` como `https://ana-morandeira.github.io` para permitir las peticiones CORS desde GitHub Pages.
4. En **Settings → Pages**, selecciona **GitHub Actions** como origen de despliegue.
5. Haz push a `main` o ejecuta manualmente el workflow. La página del proyecto estará en `https://ana-morandeira.github.io/tallerBrisa/`.

Después de crear el Blueprint, copia la URL HTTPS asignada al backend, añádele `/api` y guárdala como `VITE_API_URL` antes de ejecutar el workflow. El workflow pasa esta variable al build y falla con un mensaje claro si falta.

El workflow toma el nombre del repositorio para configurar la ruta base de Vite. En GitHub Pages se usa navegación con hash para que las rutas funcionen al recargar la página. En local se mantiene el enrutado normal del navegador y la API usa `http://localhost:8080/api`.

El backend usa H2 en memoria para esta demo: los productos de muestra se vuelven a sembrar al iniciar y cualquier dato se pierde al reiniciar. El plan gratuito de Render puede dormir el servicio tras un periodo sin tráfico, por lo que la primera petición puede tardar.
