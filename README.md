# Concesionaria Java 🚗

Sistema de gestión de vehículos desarrollado en Java, utilizando Java Swing para la interfaz gráfica y MySQL para el almacenamiento de datos.

El proyecto permite administrar vehículos y marcas de una concesionaria mediante una aplicación de escritorio.

## ✨ Funcionalidades

### Gestión de vehículos
- Registrar nuevos vehículos.
- Modificar vehículos existentes.
- Eliminar vehículos.
- Listar vehículos registrados.
- Buscar vehículos por modelo o marca.
- Filtrar vehículos por marca.
- Validación de datos ingresados.

### Gestión de marcas
- Registrar marcas.
- Modificar marcas.
- Eliminar marcas.
- Listar marcas disponibles.

## 🛠️ Tecnologías utilizadas

- **Lenguaje:** Java 8.
- **Interfaz gráfica:** Java Swing.
- **IDE:** NetBeans IDE 8.2.
- **Base de datos:** MySQL.
- **Conexión a base de datos:** JDBC (MySQL Connector/J).
- **Control de versiones:** Git y GitHub.

## 🗂️ Estructura del proyecto

```text
Concesionaria/
│
├── src/
│   ├── conexion/
│   │   └── Conexion.java
│   │
│   ├── dao/
│   │   ├── MarcaDAO.java
│   │   └── VehiculoDAO.java
│   │
│   ├── modelo/
│   │   ├── Marca.java
│   │   └── Vehiculo.java
│   │
│   └── vista/
│       ├── VentanaMarcas.java
│       └── VentanaVehiculos.java
│
├── nbproject/
├── build.xml
├── manifest.mf
└── .gitignore
```

## ⚙️ Requisitos

Para ejecutar el proyecto necesitás:

- Java JDK 8.
- NetBeans IDE 8.2.
- MySQL Server.
- MySQL Connector/J.

## 🚀 Instalación y ejecución

1. Clonar el repositorio:

```bash
git clone https://github.com/TizianoMartinez/concesionario-java.git
```

2. Crear la base de datos MySQL llamada `concesionaria`.

3. Crear las tablas necesarias para almacenar las marcas y los vehículos, respetando las relaciones utilizadas por la aplicación.

4. Configurar los datos de conexión a MySQL en la clase `Conexion.java`:
   - URL de conexión.
   - Usuario.
   - Contraseña.

5. Abrir el proyecto desde NetBeans IDE 8.2.

6. Agregar MySQL Connector/J a las bibliotecas del proyecto si todavía no está configurado.

7. Ejecutar la aplicación desde NetBeans.

## 📸 Capturas de pantalla

Próximamente se agregarán capturas de la interfaz gráfica y de las funcionalidades principales.

## 👨‍💻 Autor

**Tiziano Martinez**

Proyecto personal desarrollado con fines de aprendizaje y como parte de mi portfolio de programación.

[Ver repositorio en GitHub](https://github.com/TizianoMartinez/concesionario-java)
