# SauceDemo QA Automation - Selenium Java + TestNG + POM

Proyecto de automatización para la prueba técnica de Analista QA.

## Stack utilizado

- Java 17 LTS recomendado / Java 21 LTS compatible
- Maven
- Selenium WebDriver 4
- TestNG
- Page Object Model
- Explicit Waits
- Screenshots ante error

## Escenario automatizado

Sitio: https://www.saucedemo.com/

Usuario: `standard_user`  
Password: `secret_sauce`

Flujo cubierto:

1. Login exitoso.
2. Validación del dashboard de productos.
3. Validación de existencia de productos.
4. Validación de sesión visible mediante menú/logout.
5. Agregar 2 productos al carrito.
6. Validar cantidad en carrito.
7. Completar checkout.
8. Validar mensaje final: `Thank you for your order!`.
9. Manejo de excepciones y screenshots en caso de error.

> Nota: SauceDemo no muestra el nombre del usuario autenticado en el dashboard. Por ello, se valida la sesión mediante la visibilidad del menú y opción logout.

## Estructura

```text
src/test/java/com/qa/saucedemo
├── base
│   ├── BasePage.java
│   └── BaseTest.java
├── pages
│   ├── LoginPage.java
│   ├── InventoryPage.java
│   ├── CartPage.java
│   └── CheckoutPage.java
├── tests
│   └── PurchaseFlowTest.java
└── utils
    ├── ConfigReader.java
    └── ScreenshotUtil.java
```

## Configuración recomendada en IntelliJ IDEA

Antes de ejecutar, seleccionar un JDK LTS:

```text
File > Project Structure > Project SDK > JDK 17 o JDK 21
```

El proyecto está configurado para compilar con Java 17 mediante Maven Compiler Plugin.

## Cómo ejecutar

Desde la raíz del proyecto:

```bash
mvn clean test
```

Ejecución en modo headless:

```bash
mvn clean test -Dheadless=true
```

Ejecución con Edge:

```bash
mvn clean test -Dbrowser=edge
```

## Evidencias

Si una prueba falla, se genera screenshot en la carpeta:

```text
screenshots/
```

## Reporte TestNG

Luego de la ejecución, el reporte se genera en:

```text
target/surefire-reports/
```


## Ajuste adicional

Se configuraron ChromeOptions para desactivar el administrador de contraseñas y la alerta de contraseña comprometida de Chrome, evitando que el popup bloquee el checkout durante la ejecución automatizada.


## Ajustes de presentación técnica

- Se agregó `slf4j-simple` para evitar el warning de SLF4J sin implementación.
- Se configuró `maven-compiler-plugin` con `release 17` para mantener compatibilidad con entornos empresariales.
- Se recomienda ejecutar y presentar evidencia con JDK 17 o JDK 21 LTS.
- Si Chrome muestra un warning de CDP por versión muy reciente del navegador, no bloquea la prueba funcional; la evidencia válida es el resultado `1 test passed`, `Failures: 0`.


## Ejecución en modo demostración lenta

El proyecto incluye una pausa breve entre acciones para que el flujo se pueda observar mejor durante una prueba técnica.

Ejecutar con velocidad por defecto:

```bash
mvn clean test
```

Ajustar la pausa entre acciones, por ejemplo 1 segundo:

```bash
mvn clean test -DslowMo=1000
```

Ejecutar sin pausas demostrativas:

```bash
mvn clean test -DslowMo=0 -DfinalPause=0
```

> Nota: las pausas son solo para visualización. La sincronización real del framework sigue usando explicit waits.
