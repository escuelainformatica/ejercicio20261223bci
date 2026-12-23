import { test, expect, type Page } from '@playwright/test';

/**
 * Pruebas E2E del formulario /formulario segun el capitulo "Pruebas E2E"
 * del spec.md. Requieren la aplicacion corrienda en http://localhost:8080.
 *
 * @author Jorge Castro
 * @version 1.0
 */

/**
 * Abre el formulario y espera que este listo para interactuar.
 *
 * @param page la pagina de Playwright
 */
async function abrirFormulario(page: Page): Promise<void> {
  await page.goto('/formulario');
}

test('abrir /formulario muestra los campos y los dos botones', async ({ page }) => {
  await abrirFormulario(page);
  await expect(page.locator('label[for="alto"]')).toHaveText('Alto:');
  await expect(page.locator('label[for="ancho"]')).toHaveText('Ancho:');
  await expect(page.locator('button[name="boton1"]')).toBeVisible();
  await expect(page.locator('button[name="boton2"]')).toBeVisible();
});

test('ingresar 5 y 3 y presionar el boton de area muestra 15', async ({ page }) => {
  await abrirFormulario(page);
  await page.fill('#alto', '5');
  await page.fill('#ancho', '3');
  await page.click('button[name="boton1"]');
  await expect(page.locator('p', { hasText: 'Área calculada' })).toContainText('15');
});

test('ingresar 5 y 3 y presionar el boton de perimetro muestra 16', async ({ page }) => {
  await abrirFormulario(page);
  await page.fill('#alto', '5');
  await page.fill('#ancho', '3');
  await page.click('button[name="boton2"]');
  await expect(page.locator('p', { hasText: 'Perímetro obtenido' })).toContainText('16');
});

test('ingresar -1 muestra el mensaje de error y ningun resultado', async ({ page }) => {
  await abrirFormulario(page);
  await page.fill('#alto', '-1');
  await page.fill('#ancho', '3');
  await page.click('button[name="boton1"]');
  await expect(page.locator('span.error').first()).toContainText('debe ser mayor que cero');
  await expect(page.locator('p', { hasText: 'Área calculada' })).toContainText('Sin calcular');
});

test('ingresar abc muestra el mensaje de error y ningun resultado', async ({ page }) => {
  await abrirFormulario(page);
  await page.fill('#alto', 'abc');
  await page.fill('#ancho', '3');
  await page.click('button[name="boton1"]');
  await expect(page.locator('span.error').first()).toContainText('debe ser un número entero');
  await expect(page.locator('p', { hasText: 'Área calculada' })).toContainText('Sin calcular');
});
