// ============================================================
// ARCHIVO: README.txt - Documentación del sistema
// ============================================================

SISTEMA DE GESTIÓN DE TAREAS
=============================

DESCRIPCIÓN GENERAL:
-------------------
Sistema simple para gestionar tareas utilizando ArrayList en Java.
Permite operaciones CRUD básicas y filtrados por estado y prioridad.

ESTRUCTURA DE CLASES:
--------------------
1. Tarea.java: Representa una tarea individual
2. SistemaGestionTareas.java: Gestiona la colección de tareas
3. Main.java: Contiene casos de prueba

COMPLEJIDAD DE MÉTODOS:
-----------------------

Clase Tarea:
- Constructor: O(1)
- Getters/Setters: O(1)
- toString(): O(1)
- equals(): O(1)

Clase SistemaGestionTareas:
- Constructor: O(1)
- agregarTarea(): O(1) - amortizado
- listarTareas(): O(n)
- buscarPorId(): O(n)
- marcarCompletada(): O(n)
- eliminarTarea(): O(n)
- obtenerTareasPendientes(): O(n)
- obtenerTareasPorPrioridad(): O(n)
- obtenerTotalTareas(): O(1)
- estaVacio(): O(1)

Donde n = número de tareas en el sistema.

CARACTERÍSTICAS:
---------------
- IDs automáticos incrementales
- Validación de prioridades (1-5)
- Manejo de errores para IDs no existentes
- Mensajes descriptivos para el usuario

CASOS DE PRUEBA INCLUIDOS:
-------------------------
1. Agregar tareas válidas
2. Listar todas las tareas
3. Buscar por ID existente
4. Buscar por ID no existente
5. Marcar tareas como completadas
6. Filtrar tareas pendientes
7. Filtrar por prioridad
8. Eliminar tareas
9. Validar prioridades incorrectas
10. Verificar IDs automáticos
11. Estados límite (sistema vacío)