# Parte 1 - Respuestas Técnicas Selenium
## 1. Diferencia entre implicit wait, explicit wait y fluent wait
**Implicit Wait: Configura un tiempo de espera global para todos los elementos; puede generar retrasos innecesarios si el elemento aparece rápido.
**Explicit Wait: Aplica condiciones específicas (ej. visibilidad, clicabilidad) sobre un elemento puntual.
**Fluent Wait: Similar al explicit, pero permite definir frecuencia de polling y excepciones ignoradas.

## 2. ¿Qué problemas puede causar usar time.sleep()?

	Bloqueo del hilo: Detiene la ejecución del código por completo, sin importar si el elemento ya está listo.
	Pruebas lentas: Incrementa exponencialmente el tiempo total de la suite de pruebas (flaky tests).
	Inestabilidad: No se adapta a las fluctuaciones de rendimiento del servidor o de la red.

## 3. Qué es el Page Object Model (POM)?
Es un patrón de diseño que crea un repositorio de objetos para los elementos de las páginas web. Cada página de la aplicación tiene su propia clase.
•	Ventaja: Reduce la duplicación de código y centraliza el mantenimiento de los localizadores en un solo lugar.

## 4. ¿Cómo manejarías:
	iframes: Se cambia el contexto usando
driver.switchTo().frame(index/id/element).
Para regresar al DOM principal se usa driver.switchTo().defaultContent().

	alerts: Se gestionan con Alert alert = driver.switchTo().alert(), permitiendo usar alert.accept(), alert.dismiss() o alert.getText().

	Múltiples ventanas: Se captura el identificador base con driver.getWindowHandle(). Para iterar y cambiar entre pestañas se usa driver.getWindowHandles() y driver.switchTo().window(handle).

## 5. ¿Cómo validarías que una descarga de archivo fue exitosa?
	Verificar existencia del archivo con nombre correcto en la carpeta destino.
	Validar nombre, extensión y tamaño esperado.

## 6. ¿Qué harías si un elemento cambia dinámicamente de ID?
Se evita el uso de IDs absolutos o autogenerados. Se resuelven mediante:
	Estrategias de XPath: Funciones como contains(), starts-with() o navegando por las relaciones de parentesco del DOM (ancestor, following-sibling).
	Atributos estables: Uso de selectores CSS basados en atributos personalizados del negocio (ej. data-testid).

## 7. ¿Cómo ejecutar pruebas en paralelo?
	Usar TestNG con configuración parallel="methods" o parallel="classes".
	Integrar con Selenium Grid para distribuir en múltiples nodos.

## 8. Qué diferencia hay entre XPath y CSS Selector?

	XPath: Permite la navegación bidireccional en el DOM (hacia arriba y hacia abajo). Soporta funciones de texto complejas. Es ligeramente más lento en navegadores antiguos.
	CSS Selector: Es más rápido, nativo del navegador y tiene una sintaxis más limpia. No puede navegar hacia los elementos padres (parents) ni buscar directamente por texto.

## 9. ¿Qué es Selenium Grid?
Es una herramienta que permite ejecutar pruebas en paralelo, de forma remota y en diferentes combinaciones de navegadores (Chrome, Firefox, Edge) y sistemas operativos. Funciona bajo una arquitectura de un nodo central (Hub) que distribuye las pruebas a múltiples entornos de ejecución (Nodes).

## 10. ¿Cómo integrarías automatización en CI/CD?
Se configura un pipeline (en Jenkins, GitHub Actions o GitLab CI). El flujo consiste en:
1.	Disparar el pipeline por un webhook (ej. tras un despliegue en desarrollo).
2.	Levantar un entorno contenedorizado (Docker) con las dependencias necesarias.
3.	Ejecutar las pruebas mediante comandos de Maven (mvn test).
4.	Publicar y almacenar los reportes de salida (Allure/ExtentReports) y artefactos (logs/screenshots).

