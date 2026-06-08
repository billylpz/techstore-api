# 🛒 Tech Store API - Backend

API REST robusta desarrollada con **Spring Boot 4.0.3** para la gestión de un e-commerce de tecnología.  
Incluye seguridad avanzada, gestión de archivos en la nube y generación de documentos PDF.

# ⚠️ IMPORTANTE
- Este es un **proyecto personal y de portafolio** desarrollado con fines educativos para demostrar habilidades en el desarrollo de APIs robustas con Spring Boot. **No está diseñado ni optimizado para su uso en entornos de producción empresarial.**

- Esta API REST ha sido diseñada y optimizada específicamente para actuar como el motor de backend de una aplicación SPA (Single Page Application) desarrollada en **Angular** la cual debes descargar o clonar desde (https://github.com/billylpz/techstore-app.git). 


## 🛠️ Tecnologías

- ☕ Java 21
- 🚀 Spring Boot 4.0.3
- 🔐 Spring Security + JWT (Json Web Token)
- 🗄️ Spring Data JPA
- 🐬 MySQL
- ⚙️ Lombok & MapStruct
- ☁️ Cloudinary SDK (gestión de imágenes)
- 📄 OpenPDF (generación de comprobantes)
- 📘 Swagger / OpenAPI 3
- 🐳 Docker & Docker Compose


## 🧠 Conceptos Aplicados

- **Arquitectura Multicapa**
  - Controller
  - Service
  - Repository
  - Entity
  - DTO

- **Seguridad**
  - Autenticación y autorización basada en roles con JWT
  - Configuración de CORS

- **Validación de Datos**
  - Uso de `jakarta.validation`

- **Mapeo Eficiente**
  - Conversión de entidades a DTOs con MapStruct

- **Contenerización**
  - Docker + multi-stage builds

- **Documentación**
  - Swagger UI para exploración de endpoints


## ✨ Funcionalidades

- 📦 **Gestión de Inventario**
  - CRUD de productos, marcas y categorías

- 🧾 **Sistema de Órdenes**
  - Procesamiento de compras

- 🔐 **Seguridad**
  - Registro e inicio de sesión
  - Contraseñas encriptadas con BCrypt

- 🖼️ **Multimedia**
  - Subida, almacenamiento y eliminación de imágenes con Cloudinary

- 📄 **Reportes**
  - Generación de boleta de la orden en PDF

- 📊 **Paginación Dinámica**
  - Optimización para grandes volúmenes de datos


# 🖥️ Configuración y Ejecución

Descarga o clona el proyecto desde (https://github.com/billylpz/techstore-api.git)

## OBLIGATORIO:
- Cuenta de Cloudinary (https://cloudinary.com) utilizada para las imagenes de los productos que vayas a crear, una vez creada tu cuenta deberás ingresar a 'Settings' y ver el apartado 'API Keys' para ver los siguientes campos:
  - API Key
  - API Secret
  - Cloud Name

## 🔧 Variables de Entorno
Renombra el archivo `.env-example` a `.env` ubicado en la raiz del proyecto
(cambia los valores por tu preferencia):

```env
MYSQL_HOST_URL=localhost
MYSQL_PORT=3306
MYSQL_DB_NAME=db_tech_store
MYSQL_USERNAME=root
MYSQL_PASSWORD=tu_password

CLOUDINARY_CLOUD_NAME=tu_cloud_name
CLOUDINARY_API_KEY=tu_key
CLOUDINARY_API_SECRET=tu_secret
```

Configura tu IDE para cargar estas variables al arrancar la aplicación.
(En el caso de usar Visual Studio Code, este lo hace automático.)

> 📌 **Nota:**  
> Si usas Docker, el valor de `MYSQL_HOST_URL` debe ser `mysql-db` (nombre del servicio mysql del archivo `docker-compose`).

# ▶️ Ejecución en Local:
### ⚠️ Requisitos
- Java 21
- MySQL
- Algún editor de código como Visual Studio Code, Spring Tool Suite, Intellij IDEA, etc.


# 🐳 Para ejecución con Docker :
### ⚠️ Requisitos
- Docker Desktop instalado

## 🐳 Construcción de la Imagen Docker

- Configura las variables de entorno del archivo .env

- Crear las imagenes de la aplicación y de mysql utilizando el archivo docker-compose ejecutando el siguiente comando desde la carpeta  raiz de la app en la terminal.

```bash
docker-compose up --build
```

---

## ▶️ Arranque de aplicación

- Al ejecutar la applicación en local/docker la clase DataInitializer dentro del paquete 'config' se encarga de crear datos iniciales como los roles 'ADMIN' y 'USER' la primera vez que se ejecuta la aplicación, el usuario admin por defecto es 'admin' y la contraseña es 'admin123'.



## 📘 Acceso a la Documentación

1. Una vez que la aplicación esté corriendo y quieres ver los endpoints disponibles, puedes acceder a Swagger en:

- http://localhost:8080/swagger-ui/index.html

2. Si deseas desactivar swagger, debes descomentar las siguientes líneas del application.properties:

``` 
    springdoc.api-docs.enabled=false
    springdoc.swagger-ui.enabled=false
```
 

