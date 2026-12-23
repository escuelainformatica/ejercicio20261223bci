import { defineConfig } from '@playwright/test';

/**
 * Configuracion de las pruebas E2E de ProyectoGeometria (spec.md,
 * capitulo "Pruebas E2E").
 *
 * Requiere la aplicacion corriendo en http://localhost:8080
 * (por ejemplo: mvn spring-boot:run o java -jar target/ProyectoGeometria-1.0.jar).
 */
export default defineConfig({
  testDir: './tests',
  timeout: 30000,
  reporter: 'list',
  use: {
    baseURL: 'http://localhost:8080',
  },
  projects: [
    {
      name: 'chromium',
      use: { browserName: 'chromium' },
    },
  ],
});
