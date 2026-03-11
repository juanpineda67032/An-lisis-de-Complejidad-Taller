# Sistema de Gestión de Tareas en Java

## Descripción

El **Sistema de Gestión de Tareas** es una aplicación desarrollada en **Java** que permite administrar tareas mediante operaciones CRUD (Crear, Leer, Actualizar y Eliminar).
El sistema está diseñado para demostrar principios básicos de **programación orientada a objetos**, manejo de **colecciones en Java**, validación de datos y análisis de **complejidad algorítmica**.

Cada tarea contiene una descripción, un nivel de prioridad y un estado de finalización. El sistema utiliza una estructura dinámica (`ArrayList`) para almacenar las tareas y genera identificadores únicos automáticamente.

Este proyecto es ideal como ejemplo educativo para comprender:

* Modelado de datos en Java
* Manejo de listas dinámicas
* Implementación de lógica de negocio
* Análisis de complejidad de algoritmos

---

# Funcionalidades del Sistema

| Función                       | Descripción                                        | Complejidad |
| ----------------------------- | -------------------------------------------------- | ----------- |
| `agregarTarea()`              | Agrega una nueva tarea con descripción y prioridad | O(1)        |
| `listarTareas()`              | Muestra todas las tareas registradas               | O(n)        |
| `buscarPorId()`               | Busca una tarea específica por su ID               | O(n)        |
| `marcarCompletada()`          | Marca una tarea como completada                    | O(n)        |
| `eliminarTarea()`             | Elimina una tarea del sistema                      | O(n)        |
| `obtenerTareasPendientes()`   | Devuelve todas las tareas pendientes               | O(n)        |
| `obtenerTareasPorPrioridad()` | Filtra tareas según prioridad                      | O(n)        |
| `obtenerTotalTareas()`        | Retorna el número total de tareas                  | O(1)        |
| `estaVacio()`                 | Verifica si el sistema no tiene tareas             | O(1)        |

---

# Estructura del Proyecto

```
SistemaGestionTareas/
│
├── Tarea.java
├── SistemaGestionTareas.java
├── Main.java
└── README.md
```

### Descripción de archivos

**Tarea.java**
Modelo de datos que representa una tarea.

Atributos:

* `id` (int)
* `descripcion` (String)
* `prioridad` (int)
* `completada` (boolean)

Incluye:

* Constructor
* Getters y setters
* Método `toString()`

Complejidad de sus métodos: **O(1)**.

---

**SistemaGestionTareas.java**
Contiene la lógica principal del sistema.

Características:

* Uso de `ArrayList<Tarea>` para almacenar tareas
* Generación automática de IDs
* Métodos CRUD
* Filtros y consultas sobre las tareas
* Validación de prioridades

---

**Main.java**
Archivo de prueba que demuestra todas las funcionalidades del sistema.

Incluye:

* Creación de tareas
* Búsqueda por ID
* Eliminación de tareas
* Marcado como completadas
* Pruebas de validación
* Casos borde

---

# Instalación

## 1. Clonar el repositorio

```
git clone https://github.com/USUARIO/NOMBRE-REPOSITORIO.git
```

## 2. Entrar al directorio del proyecto

```
cd NOMBRE-REPOSITORIO
```

## 3. Compilar el proyecto

```
javac *.java
```

## 4. Ejecutar el programa

```
java Main
```

---

# Ejemplo de Uso

### Creación de tareas

```java
SistemaGestionTareas sistema = new SistemaGestionTareas();

sistema.agregarTarea("Estudiar Java", 2);
sistema.agregarTarea("Hacer ejercicio", 3);
sistema.agregarTarea("Completar proyecto", 1);

sistema.listarTareas();
```

### Salida esperada

```
ID: 1 | Descripcion: Estudiar Java | Prioridad: 2 | Completada: false
ID: 2 | Descripcion: Hacer ejercicio | Prioridad: 3 | Completada: false
ID: 3 | Descripcion: Completar proyecto | Prioridad: 1 | Completada: false
```

---

### Marcar una tarea como completada

```java
sistema.marcarCompletada(2);
```

Salida:

```
Tarea con ID 2 marcada como completada.
```

---

### Obtener tareas pendientes

```java
sistema.obtenerTareasPendientes();
```

Salida:

```
ID: 1 | Estudiar Java
ID: 3 | Completar proyecto
```

---

# Casos de Prueba Incluidos

El archivo `Main.java` incluye pruebas para verificar el funcionamiento correcto del sistema:

### Casos exitosos

* Agregar tareas correctamente
* Listar tareas existentes
* Buscar tareas por ID
* Eliminar tareas
* Marcar tareas como completadas

### Casos borde

* Buscar tareas con ID inexistente
* Eliminar tareas que no existen
* Marcar tareas inexistentes
* Crear tareas con prioridades inválidas

### Validaciones

* Prioridades fuera del rango **1-5**
* IDs inexistentes
* Sistema vacío

---

# Posibles Mejoras Futuras

El proyecto puede ampliarse con nuevas funcionalidades:

* Implementar persistencia de datos (guardar tareas en archivos o base de datos)
* Crear una interfaz gráfica (GUI)
* Implementar ordenamiento por prioridad
* Mejorar la búsqueda utilizando estructuras como `HashMap` para obtener complejidad **O(1)**
* Agregar fechas de vencimiento a las tareas
* Crear un sistema de categorías
* Implementar interfaz web usando **Spring Boot**

---

# Autor

Juan Pineda

Proyecto académico desarrollado para practicar **Java, estructuras de datos y análisis de complejidad algorítmica**.
