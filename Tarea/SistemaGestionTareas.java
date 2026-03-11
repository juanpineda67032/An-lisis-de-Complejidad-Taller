import java.util.ArrayList;

/**
 * Clase principal del Sistema de Gestión de Tareas
 * Gestiona un conjunto de tareas usando ArrayList
 */
public class SistemaGestionTareas {// Complejidad: O(1) para operaciones básicas, O(n) para búsquedas y listados
    private ArrayList<Tarea> tareas;// Almacena las tareas del sistema
    private int contadorId; // Para generar IDs automáticos
    
    /**
     * Constructor del sistema
     * Inicializa el ArrayList y el contador de IDs
     * Complejidad: O(1) - operación constante
     */
    public SistemaGestionTareas() {// Complejidad: O(1) - operación constante
        this.tareas = new ArrayList<>();// Inicializa el ArrayList para almacenar tareas
        this.contadorId = 1;// Inicializa el contador de IDs en 1
    }
    
    /**
     * Agrega una nueva tarea al sistema
     * @param descripcion Descripción de la tarea
     * @param prioridad Prioridad de la tarea (1-5)
     * Complejidad: O(1) - ArrayList.add() es O(1) amortizado
     */
    public void agregarTarea(String descripcion, int prioridad) {// Complejidad: O(1) - ArrayList.add() es O(1) amortizado
        // Validar que la prioridad esté en el rango correcto
        if (prioridad < 1 || prioridad > 5) {// Verifica que la prioridad esté entre 1 y 5
            System.out.println("Error: La prioridad debe estar entre 1 y 5");// Imprime un mensaje de error si la prioridad es inválida
            return;
        }// Crear una nueva tarea con un ID único y agregarla al ArrayList
        
        Tarea nuevaTarea = new Tarea(contadorId++, descripcion, prioridad);// Crea una nueva tarea con un ID único y la descripción y prioridad proporcionadas
        tareas.add(nuevaTarea);// Agrega la nueva tarea al ArrayList
        System.out.println("Tarea agregada con ID: " + nuevaTarea.getId());// Imprime un mensaje confirmando que la tarea ha sido agregada con su ID
    }// Complejidad: O(1) - ArrayList.add() es O(1) amortizado
    
    /**
     * Lista todas las tareas del sistema
     * Muestra por consola cada tarea con su información
     * Complejidad: O(n) - recorre todo el ArrayList una vez
     */
    public void listarTareas() {// Complejidad: O(n) - recorre todo el ArrayList una vez
        if (tareas.isEmpty()) {// Verifica si no hay tareas en el sistema
            System.out.println("No hay tareas registradas");
            return;// Imprime un mensaje indicando que no hay tareas registradas
        }// Imprime un encabezado para el listado de tareas
        
        System.out.println("\n=== LISTADO DE TAREAS ===");// Imprime un encabezado para el listado de tareas
        for (Tarea tarea : tareas) {// Itera sobre cada tarea en el ArrayList
            System.out.println(tarea);// Imprime la información de cada tarea usando el método toString() de la clase Tarea
        }// Complejidad: O(n) - recorre todo el ArrayList una vez
    }
    
    /**
     * Busca una tarea por su ID
     * @param id ID de la tarea a buscar
     * @return La tarea encontrada o null si no existe
     * Complejidad: O(n) - en el peor caso recorre todo el ArrayList
     */
    public Tarea buscarPorId(int id) {// Complejidad: O(n) - en el peor caso recorre todo el ArrayList
        for (Tarea tarea : tareas) {// Itera sobre cada tarea en el ArrayList
            if (tarea.getId() == id) {// Compara el ID de la tarea actual con el ID buscado
                return tarea;// Si encuentra una coincidencia, devuelve la tarea encontrada
            }// Complejidad: O(n) - en el peor caso recorre todo el ArrayList
        }// Si no se encuentra ninguna tarea con el ID proporcionado, devuelve null
        return null;// Complejidad: O(n) - en el peor caso recorre todo el ArrayList
    }
    
    /**
     * Marca una tarea como completada
     * @param id ID de la tarea a marcar
     * Complejidad: O(n) - requiere buscar la tarea primero
     */
    public void marcarCompletada(int id) {// Complejidad: O(n) - requiere buscar la tarea primero
        Tarea tarea = buscarPorId(id);// Busca la tarea por su ID usando el método buscarPorId
        if (tarea != null) {// Si la tarea existe, marca su estado como completada
            tarea.setCompletada(true);// Marca la tarea como completada
            System.out.println("Tarea " + id + " marcada como completada");// Imprime un mensaje confirmando que la tarea ha sido marcada como completada
        } else {// Si no se encuentra la tarea, imprime un mensaje indicando que no se encontró la tarea con el ID proporcionado
            System.out.println("No se encontró tarea con ID: " + id);// Imprime un mensaje indicando que no se encontró la tarea con el ID proporcionado
        }// Complejidad: O(n) - requiere buscar la tarea primero
    }
    
    /**
     * Elimina una tarea del sistema
     * @param id ID de la tarea a eliminar
     * Complejidad: O(n) - buscar (O(n)) + eliminar (O(n)) = O(n)
     */
    public void eliminarTarea(int id) {// Complejidad: O(n) - buscar (O(n)) + eliminar (O(n)) = O(n)
        Tarea tarea = buscarPorId(id);// Busca la tarea por su ID usando el método buscarPorId
        if (tarea != null) {// Si la tarea existe, elimínala del ArrayList
            tareas.remove(tarea);// Elimina la tarea del ArrayList
        System.out.println("Tarea " + id + " eliminada");// Imprime un mensaje confirmando que la tarea ha sido eliminada
        } else {// Si no se encuentra la tarea, imprime un mensaje indicando que no se encontró la tarea con el ID proporcionado
            System.out.println("No se encontró tarea con ID: " + id);// Imprime un mensaje indicando que no se encontró la tarea con el ID proporcionado
        }
    }
    
    /**
     * Obtiene todas las tareas pendientes (no completadas)
     * Muestra por consola las tareas pendientes
     * Complejidad: O(n) - recorre todo el ArrayList una vez
     */
    public void obtenerTareasPendientes() {// Complejidad: O(n) - recorre todo el ArrayList una vez
        boolean hayPendientes = false;// Bandera para verificar si hay tareas pendientes
        System.out.println("\n=== TAREAS PENDIENTES ===");// Imprime un encabezado para el listado de tareas pendientes
        
        for (Tarea tarea : tareas) {// Itera sobre cada tarea en el ArrayList
            if (!tarea.isCompletada()) {// Si la tarea no está completada, imprímela
                System.out.println(tarea);// Imprime la información de la tarea pendiente usando el método toString() de la clase Tarea
                hayPendientes = true;// Si se encuentra al menos una tarea pendiente, cambia la bandera a true
            }
        }
        
        if (!hayPendientes) {// Si no se encontraron tareas pendientes, imprime un mensaje indicando que no hay tareas pendientes
            System.out.println("No hay tareas pendientes");// Imprime un mensaje indicando que no hay tareas pendientes
        }
    }
    
    /**
     * Obtiene todas las tareas de una prioridad específica
     * @param prioridad Prioridad a filtrar (1-5)
     * Complejidad: O(n) - recorre todo el ArrayList una vez
     */
    public void obtenerTareasPorPrioridad(int prioridad) {// Complejidad: O(n) - recorre todo el ArrayList una vez
        if (prioridad < 1 || prioridad > 5) {// Verifica que la prioridad esté entre 1 y 5
            System.out.println("Error: La prioridad debe estar entre 1 y 5");// Imprime un mensaje de error si la prioridad es inválida
            return;// Si la prioridad es válida, continúa con la búsqueda de tareas por esa prioridad
        }
        
        boolean hayTareas = false;// Bandera para verificar si hay tareas con la prioridad especificada
        System.out.println("\n=== TAREAS CON PRIORIDAD " + prioridad + " ===");// Imprime un encabezado para el listado de tareas con la prioridad especificada
        
        for (Tarea tarea : tareas) {// Itera sobre cada tarea en el ArrayList
            if (tarea.getPrioridad() == prioridad) {// Si la tarea tiene la prioridad especificada, imprímela
                System.out.println(tarea);// Imprime la información de la tarea con la prioridad especificada usando el método toString() de la clase Tarea
                hayTareas = true;// Si se encuentra al menos una tarea con la prioridad especificada, cambia la bandera a true
            }// Complejidad: O(n) - recorre todo el ArrayList una vez
        }
        
        if (!hayTareas) {// Si no se encontraron tareas con la prioridad especificada, imprime un mensaje indicando que no hay tareas con esa prioridad
            System.out.println("No hay tareas con prioridad " + prioridad);// Imprime un mensaje indicando que no hay tareas con esa prioridad
        }// Complejidad: O(n) - recorre todo el ArrayList una vez
    }
    
    /**
     * Obtiene el número total de tareas
     * @return cantidad de tareas en el sistema
     * Complejidad: O(1) - ArrayList.size() es O(1)
     */
    public int obtenerTotalTareas() {// Complejidad: O(1) - ArrayList.size() es O(1)
        return tareas.size();// Devuelve el número total de tareas en el sistema usando el método size() de ArrayList, que es O(1)
    }
    
    /**
     * Verifica si el sistema tiene tareas
     * @return true si no hay tareas, false en caso contrario
     * Complejidad: O(1) - ArrayList.isEmpty() es O(1)
     */
    public boolean estaVacio() {// Complejidad: O(1) - ArrayList.isEmpty() es O(1)
        return tareas.isEmpty();// Devuelve true si el sistema no tiene tareas usando el método isEmpty() de ArrayList, que es O(1)
    }
    
}// Complejidad: O(1) para operaciones básicas, O(n) para búsquedas y listados