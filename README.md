# 📚 Sistema de Gestión de Biblioteca - JPA/Hibernate

<div align="center">

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Hibernate](https://img.shields.io/badge/Hibernate-6.3.1-59666C?style=for-the-badge&logo=hibernate)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9-C71A36?style=for-the-badge&logo=apache-maven)
![License](https://img.shields.io/badge/License-Educational-green?style=for-the-badge)

**Aplicación Java completa para la gestión de biblioteca local**  
*Desarrollada con JPA/Hibernate y una interfaz gráfica Swing*

[Características](#-características) • [Instalación](#-instalación) • [Uso](#-uso) • [Documentación](#-documentación)

</div>

---

## 🎯 Descripción

Sistema de gestión bibliotecaria que permite **registrar y administrar autores, libros y préstamos** utilizando **JPA/Hibernate** como capa de persistencia y **MySQL** como base de datos. El proyecto implementa una arquitectura en capas con separación clara entre la lógica de acceso a datos, servicios de negocio e interfaz de usuario.

### ✨ Características Destacadas

- 🔄 **Persistencia automática** con Hibernate (creación automática de tablas)
- 🏗️ **Arquitectura en capas**: DAO, Service, UI
- 🔗 **Relaciones JPA** correctamente implementadas (@OneToMany, @ManyToOne)
- ⚡ **Lazy Loading** para optimización de consultas
- 🎨 **Interfaz gráfica Swing** intuitiva con pestañas
- 📊 **Operaciones CRUD** completas para todas las entidades
- 🔍 **Búsquedas** avanzadas (ej: libros por autor)
- ✅ **Validaciones** con anotaciones JPA (unique, nullable)

---

## 🛠️ Tecnologías

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| **Java** | 17 | Lenguaje de programación |
| **Jakarta Persistence API** | 3.1.0 | Especificación JPA |
| **Hibernate ORM** | 6.3.1.Final | Implementación JPA |
| **MySQL** | 8.0+ | Base de datos relacional |
| **Maven** | 3.6+ | Gestión de dependencias |
| **Swing** | JDK 17 | Framework UI |

---

## 📋 Requisitos Previos

Antes de comenzar, asegúrate de tener instalado:

- ✅ **JDK 17** o superior → [Descargar](https://www.oracle.com/java/technologies/downloads/#java17)
- ✅ **MySQL 8.0** o superior → [Descargar](https://dev.mysql.com/downloads/mysql/)
- ✅ **Apache Maven 3.6** o superior → [Descargar](https://maven.apache.org/download.cgi)

### Verificar instalación:

```bash
java -version    # Debe mostrar Java 17+
mvn -version     # Debe mostrar Maven 3.6+
mysql --version  # Debe mostrar MySQL 8.0+
```

---

## 🚀 Instalación

### 1️⃣ Clonar el repositorio

```bash
git clone https://github.com/AndreSaul16/JPA-tras-la-biblioteca.git
cd JPA-tras-la-biblioteca
```

### 2️⃣ Configurar la base de datos

**Opción A - Creación automática (Recomendado):**

MySQL debe estar corriendo. Hibernate creará las tablas automáticamente al ejecutar la aplicación.

**Opción B - Creación manual:**

```bash
mysql -u TU_USUARIO -p
```

```sql
CREATE DATABASE biblioteca_jpa CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
EXIT;
```

O usar el script incluido:

```bash
mysql -u TU_USUARIO -p < create_database.sql
```

### 3️⃣ Configurar credenciales

Edita `src/main/resources/META-INF/persistence.xml`:

```xml
<property name="jakarta.persistence.jdbc.user" value="TU_USUARIO"/>
<property name="jakarta.persistence.jdbc.password" value="TU_CONTRASEÑA"/>
```

### 4️⃣ Compilar el proyecto

```bash
mvn clean package
```

### 5️⃣ Ejecutar la aplicación

```bash
java -jar target/biblioteca-jpa-1.0-SNAPSHOT-jar-with-dependencies.jar
```

---

## 💻 Uso

La aplicación cuenta con una interfaz gráfica organizada en **3 pestañas principales**:

### 📖 Pestaña Autores

- **Registrar** nuevos autores con nombre y nacionalidad
- **Listar** todos los autores registrados
- **Vincular** autores a libros

**Ejemplo:**
```
Nombre: Gabriel García Márquez
Nacionalidad: Colombiano
```

### 📚 Pestaña Libros

- **Registrar** libros con título, ISBN, año y autor
- **Listar** todos los libros disponibles
- **Buscar** libros filtrando por autor

**Ejemplo:**
```
Título: Cien años de soledad
ISBN: 978-0307474728
Año: 1967
Autor: Gabriel García Márquez
```

### 🔖 Pestaña Préstamos

- **Registrar** nuevos préstamos con fechas
- **Listar** préstamos activos y devueltos
- **Marcar** préstamos como devueltos (actualiza fecha automáticamente)

**Ejemplo:**
```
Libro: Cien años de soledad
Fecha Inicio: 2025-01-15
Fecha Fin: 2025-02-15
Estado: No devuelto → Devuelto
```

---

## 🏗️ Arquitectura del Proyecto

```
📦 biblioteca-jpa
├── 📂 src/main/java/com/biblioteca/
│   ├── 📂 dao/                    # Data Access Objects (patrón DAO)
│   │   ├── IGenericDAO.java       # Interfaz genérica CRUD
│   │   ├── GenericDAOImpl.java    # Implementación base con JPA
│   │   ├── AutorDAO.java          
│   │   ├── LibroDAO.java          
│   │   └── PrestamoDAO.java       
│   ├── 📂 entidades/              # Entidades JPA
│   │   ├── Autor.java             # @Entity - @OneToMany
│   │   ├── Libro.java             # @Entity - @ManyToOne
│   │   └── Prestamo.java          # @Entity
│   ├── 📂 services/               # Capa de servicios
│   │   ├── BibliotecaService.java
│   │   └── BibliotecaServiceImpl.java
│   └── 📂 main/                   # Interfaz gráfica Swing
│       ├── BibliotecaApp.java     # Aplicación principal
│       ├── AutorPanel.java
│       ├── LibroPanel.java
│       └── PrestamoPanel.java
├── 📂 src/main/resources/META-INF/
│   └── persistence.xml            # Configuración JPA/Hibernate
├── 📄 pom.xml                     # Dependencias Maven
├── 📄 create_database.sql         # Script SQL
└── 📄 README.txt                  # Manual completo
```

---

## 📊 Modelo de Datos

### Diagrama de Relaciones

```
┌─────────────┐         ┌─────────────┐         ┌─────────────┐
│   Autor     │         │    Libro    │         │  Prestamo   │
├─────────────┤         ├─────────────┤         ├─────────────┤
│ 🔑 id       │◄───┐    │ 🔑 id       │◄───┐    │ 🔑 id       │
│ 📝 nombre   │    │    │ 📝 titulo   │    │    │ 📅 fecha_i  │
│ 🌍 nacion.  │    │    │ 📘 isbn(UK) │    │    │ 📅 fecha_f  │
│             │    │    │ 🔢 anyo     │    │    │ ☑️  devuelto │
│             │    │    │ 🔗 id_autor │    │    │ 🔗 id_libro │
└─────────────┘    │    └─────────────┘    │    └─────────────┘
                   │                       │
            @OneToMany              @OneToMany
            (1) ────────── (N)      (1) ────────── (N)
```

### Relaciones JPA

| Relación | Tipo | Cardinalidad | Anotación |
|----------|------|--------------|-----------|
| Autor → Libro | Uno a Muchos | 1:N | `@OneToMany(mappedBy="autor")` |
| Libro → Autor | Muchos a Uno | N:1 | `@ManyToOne` + `@JoinColumn` |
| Libro → Prestamo | Uno a Muchos | 1:N | `@OneToMany(mappedBy="libro")` |
| Prestamo → Libro | Muchos a Uno | N:1 | `@ManyToOne` + `@JoinColumn` |

---

## 🔧 Anotaciones JPA Implementadas

### Mapeo de Entidades

```java
@Entity  // Marca la clase como entidad JPA
public class Autor {
    @Id  // Clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-incremental
    private Long id;
    
    @Column(nullable = false)  // Campo obligatorio
    private String nombre;
    
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL)
    private List<Libro> libros;
}
```

### Configuraciones Clave

- **`FetchType.LAZY`**: Carga perezosa para mejorar rendimiento
- **`CascadeType.ALL`**: Operaciones en cascada (guardar, eliminar)
- **`orphanRemoval = true`**: Elimina entidades huér fanas
- **`@Column(unique = true)`**: Restricción de unicidad (ISBN)

---

## 📖 Documentación

### Archivos Incluidos

- **`README.txt`** - Manual completo de usuario con instrucciones paso a paso
- **`create_database.sql`** - Script SQL con estructura y datos de ejemplo
- **`persistence.xml`** - Configuración completa de JPA/Hibernate

### Métodos Hibernate Utilizados

| Método | Propósito |
|--------|-----------|
| `EntityManager.persist()` | Guardar nuevas entidades |
| `EntityManager.merge()` | Actualizar entidades existentes |
| `EntityManager.find()` | Buscar entidad por ID |
| `TypedQuery` | Consultas JPQL personalizadas |
| `EntityTransaction` | Gestión transaccional |

---

## 🐛 Solución de Problemas

### ❌ Error: "Access Denied for user"

**Solución**: Verifica las credenciales en `persistence.xml`

### ❌ Error: "Unknown database"

**Solución**: Crea la base de datos manualmente:
```sql
CREATE DATABASE biblioteca_jpa;
```

### ❌ Error: "Main method not found"

**Solución**: Ejecuta con el JAR completo:
```bash
java -jar target/biblioteca-jpa-1.0-SNAPSHOT-jar-with-dependencies.jar
```

---

## 📦 Entregables del Proyecto

- ✅ Código fuente completo
- ✅ Archivos de configuración (pom.xml, persistence.xml)
- ✅ Script SQL para creación de base de datos
- ✅ Documentación de anotaciones JPA
- ✅ README con instrucciones de ejecución
- ✅ JAR ejecutable con todas las dependencias

---

## 👨‍💻 Desarrollo

**Proyecto desarrollado para**: Junta del Barrio - Biblioteca Local  
**Fecha**: Noviembre 2025  
**Objetivo**: Sistema de gestión bibliotecaria con JPA/Hibernate

### Cumplimiento de Requisitos

| Requisito | Estado |
|-----------|--------|
| Base de datos MySQL `biblioteca_jpa` | ✅ |
| Tablas: Autor, Libro, Prestamo | ✅ |
| Relaciones JPA (@OneToMany, @ManyToOne) | ✅ |
| persistence.xml configurado | ✅ |
| Entidades con anotaciones JPA | ✅ |
| Operaciones CRUD completas | ✅ |
| Métodos Hibernate (find, save, etc.) | ✅ |
| Interfaz gráfica Swing | ✅ |
| Compatibilidad Java 17 | ✅ |
| Script SQL | ✅ |
| Documentación | ✅ |

---

## 📄 Licencia

Proyecto educativo - Todos los derechos reservados © 2025

---

<div align="center">

**⭐ Si este proyecto te fue útil, dale una estrella en GitHub ⭐**

</div>
