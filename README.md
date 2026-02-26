# Rest Client Geographic

**Rest Client Geographic** is a Spring Boot 3.5.11-based RESTful service written in **Java 21**. It provides a clean interface to interact with the **Country–State–City (CSC) API** using Spring’s `RestClient`. The service retrieves countries, states, and cities, and maps ISO2 codes to human-readable country names.

---

## Technology Stack

* **Java 21**
* **Spring Boot 3.5.11**
* **Spring Web / RestClient**
* **Springdoc OpenAPI (Swagger UI)**
* **Maven** for dependency management
* **VS Code / IntelliJ** for development

---

## Features

* Retrieve countries, states, and cities from the CSC API
* Convert ISO2 country codes to full country names
* Configurable **connect timeout** and **read timeout** for external API calls
* Swagger UI for API documentation and testing

---

## Notes

* **Java 21** recommended to avoid deprecated Locale constructors
* **Spring Boot 3.5.11** for modern Spring features and RestClient
* Use **static utility methods** for ISO2 → country name conversion for simplicity
