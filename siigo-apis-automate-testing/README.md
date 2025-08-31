# 🧪 Siigo APIs Automated Testing

Este proyecto implementa pruebas automatizadas de APIs REST utilizando **Karate**, **Java 17** y **Maven**.  
El objetivo es validar endpoints de manera confiable y fácilmente mantenible gracias a la separación por recursos y features.

---

## 🧰 Tecnologías y Herramientas

- ✅ Java 17
- ✅ Maven 3.11+
- ✅ Karate DSL 1.5.0
- ✅ JUnit 5
- ✅ Surefire Plugin 3.0.0

---

## 📁 Estructura del Proyecto


```
siigo-apis-automate-testing/
├── src/
│ ├── main/
│ │ └── resources/
│ │ └── json/ # Archivos JSON para requests
│ └── test/
│ └── java/co/com/siigo/crud/
│ ├── delete/ # Features de eliminación
│ │ └── execute-custom-delete-endpoint.feature
│ ├── get/ # Features de consulta
│ │ └── fetches-user-list.feature
│ ├── post/ # Features de creación
│ │ └── create-user.feature
│ └── put/ # Features de actualización
│ └── update-user.feature
│ └── RunnerAllTest.java # Runner general de pruebas
├── pom.xml # Configuración Maven
├── karate-config.js # Configuración global de Karate
└── README.md # Este archivo
```
---

## 🚀 Requisitos Previos

- [x] Java 17 instalado (`java -version`)
- [x] Maven 3.11 o superior (`mvn -version`)
- [x] IDE (IntelliJ IDEA recomendado)
- [x] Acceso a Internet (para ejecutar pruebas sobre `https://reqres.in`)

---
## 🔧 Instalación y Configuración

Instalar dependencias sin correr pruebas:

```
mvn clean install -DskipTests
```

🧪 Ejecución de Pruebas

Para ejecutar todas las pruebas:

```
mvn clean test
```

Para ejecutar un runner específico (ejemplo RunnerAllTest):

```
mvn clean test -Dtest=RunnerAllTest
```

📊 Reportes Generados

Después de correr las pruebas, Karate genera reportes automáticamente:
```
Tipo de Reporte	Ruta
Karate HTML Report	target/karate-reports/karate-summary.html
Karate JSON Report	target/karate-reports/
```

📦 Buenas Prácticas

Colocar los bodies de request en src/main/resources/json para mantener limpio el código.
Agrupar features por verbo HTTP (get/, post/, put/, delete/).
Definir variables globales en karate-config.js (ej.urlBase).
Usar RunnerAllTest para ejecución completa en CI/CD.