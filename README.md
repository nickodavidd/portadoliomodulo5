# Proyecto de Automatización BDD - Evaluación

Este proyecto implementa pruebas automatizadas usando **Cucumber + Selenium WebDriver + JUnit**.

## 📌 Requerimientos Previos
- Java 8 o superior instalado
- Maven instalado
- Google Chrome instalado

## 🚀 Instalación de dependencias
```bash
mvn clean install
```

## ▶️ Ejecución de pruebas
- **Todas las pruebas**:
```bash
mvn test
```
- **Solo pruebas con tag @Login**:
```bash
mvn test -Dcucumber.filter.tags="@Login"
```

## 📊 Reportes
- **HTML**: `target/cucumber-reports.html`
- **JSON**: `target/cucumber.json`

## ⚙️ Configuración de la URL
La URL de la aplicación bajo prueba está definida en:
```
src/test/java/steps/StepsLogin.java
```
Actualmente está configurada como:
```java
driver.get("https://miapp.com/login");
```
Reemplázala por la URL real si es necesario.
