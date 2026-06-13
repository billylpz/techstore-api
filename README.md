# 🛒 Tech Store API - Backend (Java 21)

API REST robusta desarrollada con **Spring Boot 4.0.3** para la gestión de un e-commerce de tecnología.  
Incluye seguridad avanzada, gestión de archivos en la nube y generación de documentos PDF.

# ⚠️ IMPORTANTE

- Esta API REST ha sido diseñada y optimizada específicamente para actuar como el motor de backend de una aplicación SPA (Single Page Application) desarrollada en **Angular** la cual debes descargar o clonar desde (https://github.com/billylpz/techstore-app.git). 

- Este es un **proyecto personal y de portafolio** desarrollado con fines educativos para demostrar habilidades en el desarrollo de APIs robustas con Spring Boot. **No está diseñado ni optimizado para su uso en entornos de producción empresarial.**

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

- 🔐 **Seguridad**
  - Registro e inicio de sesión de usuarios mediante JWT, con control de acceso basado en roles (Administrador y Cliente).
  - Contraseñas encriptadas con BCrypt

- 📦 **Gestión de Inventario (Admin)**
  - Mantenimiento de productos, marcas, categorías y usuarios.
  - Búsqueda y filtrado avanzado:
    - Usuarios por nombre o apellido.
    - Marcas, categorías y productos por nombre y estado.

- 🖼️ Gestión Multimedia
  - Integración con Cloudinary.
  - Subida, almacenamiento y eliminación de imágenes de productos.

- 📊 **Paginación Dinámica**
  - Optimización para grandes volúmenes de datos.

- 🧾 **Sistema de Órdenes**
  - Procesamiento eficaz de validación para generar compras.

- 📄 **Reportes**
  - Generación de boleta de la orden en formato PDF con detalles de la transacción.


# 🖥️ Configuración y Ejecución

Descarga o clona el proyecto desde (https://github.com/billylpz/techstore-api.git)

## ▶️ Ejecución en Local:
### ✔️ Requisitos
- **Java 21** o superior
- **MySQL 8.4.7** o superior
- Editor de código como Visual Studio Code, Spring Tool Suite, Intellij IDEA, etc.


## 🐳 Ejecución con Docker :
### ✔️ Requisitos
- **Docker Desktop**
- Crear imagen docker **(Ver sección Construcción de Imagen Docker)**

## ⚠️ OBLIGATORIO:
- Cuenta de Cloudinary (https://cloudinary.com) utilizada para las imagenes de los productos que vayas a crear, una vez creada tu cuenta deberás ingresar a 'Settings' y ver el apartado 'API Keys' para ver los siguientes campos:
  - API Key
  - API Secret
  - Cloud Name

Una vez obtenido estos keys deberás ingresarlos en el archivo application.properties en los campos correspondientes:

```
Debe quedar así:

cloudinary.cloud_name=${CLOUDINARY_CLOUD_NAME:tu_cloud_name}
cloudinary.api_key=${CLOUDINARY_API_KEY:tu_api_key}
cloudinary.api_secret=${CLOUDINARY_API_SECRET:tu_api_secret}
```

> 📌 **Nota:**  
> - Recuerda usar los datos correspondientes para la conexión con MySQL de tu ordenador.
> - Si deseas usar variables de entorno en vez de modificar el archivo application.properties lee la siguiente sección. 

## 🔧 Variables de Entorno
Renombra el archivo `.env-example` a `.env` ubicado en la raiz del proyecto
y cambia los valores por tu preferencia:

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

- Configura tu IDE para cargar estas variables en el application.properties al arrancar la aplicación.
(En el caso de usar Visual Studio Code, este lo hace automático).


## 🐳 Construcción de Imagen Docker

- Configura las variables de entorno del archivo .env
- El valor de `MYSQL_HOST_URL` debe ser `mysql-db` (nombre del servicio mysql del archivo `docker-compose` de este proyecto).

- ⚠️ ***EN CASO YA TENGAS UNA BASE DE DATOS MYSQL EXISTENTE EN TU ENTORNO DOCKER, DEBERAS***:
  - Usar los valores respectivos de tu conexión MySQL existente para las variables `MYSQL_HOST_URL`, `MYSQL_PORT`, `MYSQL_USERNAME`, `MYSQL_PASSWORD` en el archivo .env
  - Eliminar lo siguiente del archivo docker-compose:
   ```
    mysql-db:
      image: mysql:8.4.7
      container_name: mysql-db
      restart: always
      environment:
        MYSQL_ROOT_PASSWORD: ${MYSQL_PASSWORD}
        MYSQL_DATABASE: ${MYSQL_DB_NAME}
      ports:
        - "3303:${MYSQL_PORT}"
      networks:
        - mi-red
   ```
  - Eliminar lo siguiente del servicio techstore-api del archivo docker-compose:
  ```
  depends_on:
      - mysql-db
  ```

- Una vez configurado correctamente, procedemos a crear y ejecutar los contenedores docker utilizando el archivo docker-compose ejecutando el siguiente comando desde la carpeta raiz de la aplicación en la terminal:

```bash
docker-compose up --build
```

- Verificar la creación correcta de los contenedores en Docker Desktop.


# ▶️ Inicio de aplicación

 Al ejecutar la aplicación por primera vez, la clase DataSeeder dentro del paquete 'config' se encargará de crear datos iniciales como:
- Roles 'ADMIN' y 'USER' 
- Usuario con privilegios ADMIN con credenciales: ***username 'admin' y contraseña 'admin123'***.
- Marcas para los productos
- Categorías para los productos
- Conjunto de Productos (sin imágenes, deberás añadirle)

> 📌 **Nota:**  
> *Los datos iniciales de marcas, categorías y productos son leídos en formato json desde la carpeta /resources/seeds/*

- Ingresar a la url ``http://localhost:8080/api/products/by-filter-active`` desde nuestro navegador o Postman el cual nos debe devolver una lista json de productos, certificando así que la aplicación se ha ejecutado éxitosamente.


# 📘 Acceso a la Documentación

1. Una vez que la aplicación esté corriendo y quieres ver los endpoints disponibles, puedes acceder a Swagger en:

- http://localhost:8080/swagger-ui/index.html

2. Si deseas desactivar swagger, debes descomentar las siguientes líneas del application.properties:

``` 
    springdoc.api-docs.enabled=false
    springdoc.swagger-ui.enabled=false
```


Desarrollado por [Billy López](https://github.com/billylpz)

