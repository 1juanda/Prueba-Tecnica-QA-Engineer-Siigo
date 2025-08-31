# 🧪 Siigo Web Automate Testing

Este repositorio contiene las **pruebas automatizadas de interfaz web** para la plataforma **Siigo**, desarrolladas en **Java 11** usando **Serenity BDD**, **Cucumber** y **Maven**.
Estas pruebas permiten validar funcionalidades clave del sistema Siigo, garantizando calidad en ambientes de testing automatizado.

---

## 🧰 Tecnologías y Herramientas

- ✅ Java 11
- ✅ Maven 3.9+
- ✅ Serenity BDD 4.2.30
- ✅ Cucumber
- ✅ WebDriverManager

---

## 📁 Estructura del Proyecto

```
siigo-web-automate-testing/
├── src/
│ ├── main/
│ │ └── java/
│ │ └── com/siigo/
│ │ ├── questions/ # Preguntas para validaciones (Screenplay pattern)
│ │ ├── tasks/ # Tareas o acciones que realiza el actor
│ │ └── userinterfaces/ # Objetos Page Object Model (POM)
│ ├── test/
│ │ ├── java/
│ │ │ └── com/siigo/
│ │ │ ├── runners/ # Clases Runner de Cucumber
│ │ │ └── steps/ # Definición de pasos (Step Definitions)
│ │ └── resources/
│ │ └── features/ # Archivos feature de Cucumber (*.feature)
│ │ ├── login.feature
│ │ └── creacion_cliente.feature
│ └── serenity.conf # Configuración Serenity
│ └── serenity.properties # Propiedades Serenity
├── target/ # Carpeta generada tras la compilación
├── pom.xml # Archivo de configuración Maven
└── README.md # Este archivo
```
---

## 🚀 Requisitos Previos

Asegúrate de tener instalado y configurado correctamente:

- [x] Java 11 (`java -version`)
- [x] Maven 3.9+ (`mvn -version`)
- [x] Navegador compatible (Chrome, Firefox, etc.) y WebDriverManager para manejo automático de drivers

---

## ⚙️ Instalación y Ejecución

Clona el repositorio y ejecuta el build para descargar las dependencias:

```
git clone <url-del-repositorio>
cd siigo-web-automate-testing
mvn clean install -DskipTests
```
🧪 Ejecutar pruebas

Para ejecutar todos los tests (por defecto se ejecutan los runners):
```
mvn clean test
```
Para ejecutar un runner específico, por ejemplo el runner de login:
```
mvn clean test -Dtest=RunTestLoginTest
```
📊 Reportes Generados

Después de ejecutar las pruebas, los reportes se generan automáticamente y puedes encontrarlos en:
target/site/serenity/index.html — Reporte HTML completo de Serenity
target/cucumber.json — Reporte en formato JSON para integraciones
target/surefire-reports/ — Logs y reportes generados por Maven Surefire

🔄 Funcionalidades adicionales

Manejo de WebDriver automático con WebDriverManager
Estructura basada en Screenplay para mejor mantenibilidad
Reportes detallados con screenshots y timeline
Soporte para tags en Cucumber para ejecución selectiva