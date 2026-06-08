# 🛒 Tech Store API - Backend

API REST robusta desarrollada con **Spring Boot 4.0.3** para la gestión de un e-commerce de tecnología.  
Incluye seguridad avanzada, gestión de archivos en la nube y generación de documentos PDF.

---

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

---

## 🧠 Conceptos Aplicados

- **Arquitectura Multicapa**
  - Controller
  - Service
  - Repository
  - Entity
  - DTO

- **Seguridad**
  - Autenticación y autorización basada en roles con JWT

- **Validación de Datos**
  - Uso de `jakarta.validation`

- **Mapeo Eficiente**
  - Conversión de entidades a DTOs con MapStruct

- **Contenerización**
  - Docker + multi-stage builds

- **Documentación**
  - Swagger UI para exploración de endpoints

---

## ✨ Funcionalidades

- 📦 **Gestión de Inventario**
  - CRUD de productos, marcas y categorías

- 🧾 **Sistema de Órdenes**
  - Procesamiento de compras
  - Control de stock

- 🔐 **Seguridad**
  - Registro e inicio de sesión
  - Contraseñas encriptadas con BCrypt

- 🖼️ **Multimedia**
  - Subida, almacenamiento y eliminación de imágenes con Cloudinary

- 📄 **Reportes**
  - Generación de boleta de la orden en PDF

- 📊 **Paginación Dinámica**
  - Optimización para grandes volúmenes de datos

---

## 🖥️ Configuración y Ejecución

### ⚠️ Prerrequisitos

#### Para ejecución local:
- Java 21 instalado
- MySQL instalado y en ejecución

## OBLIGATORIO:
- Cuenta de Cloudinary (https://cloudinary.com) utilizada para las imagenes de los productos que vayas a crear, una vez creada tu cuenta deberás ingresar a 'Settings' y ver el apartado 'API Keys' para ver los siguientes campos:
  - API Key
  - API Secret
  - Cloud Name

### Para ejecución con Docker 🐳:
- Docker Desktop instalado

---

## 🔧 Variables de Entorno
Renombra el archivo `.env-example` a `.env` ubicado en la raiz del proyecto
(cambia los valores por tu preferencia):

```env
MYSQL_HOST_URL=localhost
MYSQL_PORT=3306
MYSQL_DB_NAME=db_tech_store
MYSQL_ROOT_PASSWORD=tu_password

CLOUDINARY_CLOUD_NAME=tu_cloud_name
CLOUDINARY_API_KEY=tu_key
CLOUDINARY_API_SECRET=tu_secret
```

Configura tu IDE para que cargue estas variables al arrancar la aplicación.
(En el caso de usar Visual Studio Code, este lo hace automático.)

> 📌 **Nota:**  
> Si usas Docker, el valor de `MYSQL_HOST_URL` debe ser `mysql-db` (nombre del servicio en `docker-compose`).

## 🐳 Construcción de la Imagen Docker (OPCIONAL)

Crear las imagenes de la app y de mysql utilizando el archivo docker-compose ejecutando el siguiente comando desde la carpeta  raiz de la app en la terminal.

```bash
docker-compose up --build
```

---

## ▶️ Ejecución en Local

1. Asegúrate de tener MySQL corriendo y crea la base de datos:

```sql
CREATE DATABASE db_tech_store;
```

2. Ejecutar en orden los querys sql con MySql Workbench el archivo 'data.sql' ubicado en la carpeta raiz.

3. Una vez hecho, puedes ejecutar la applicación. 

4. La clase DataInitializer dentro del paquete 'config' se encarga de crear datos iniciales como los roles 'ADMIN' y 'USER' la primera vez que se ejecuta la aplicación, el usuario admin por defecto es 'admin' y la contraseña es 'admin123'.



## 📘 Acceso a la Documentación

1. Una vez que la aplicación esté corriendo, puedes acceder a Swagger en:

- http://localhost:8080/swagger-ui/index.html

2. Si deseas desactivar swagger, debes descomentar las siguientes líneas del application.properties:

``` 
    springdoc.api-docs.enabled=false
    springdoc.swagger-ui.enabled=false
```

