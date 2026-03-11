/**
 * Clase principal que contiene el método main para probar el sistema
 */
public class MainTarea {// Clase principal que contiene el método main para probar el sistema
     /**
     * Método principal que ejecuta las pruebas del sistema
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {// Método principal que ejecuta las pruebas del sistema
        SistemaGestionTareas sistema = new SistemaGestionTareas();// Crea una instancia del sistema de gestión de tareas
        
        System.out.println("=================================");// Imprime una línea de separación para mejorar la legibilidad de la salida
        System.out.println("SISTEMA DE GESTIÓN DE TAREAS");// Imprime el título del sistema
        System.out.println("=================================\n");// Imprime una línea de separación para mejorar la legibilidad de la salida
        
        // PRUEBA 1: Agregar tareas válidas
        System.out.println("--- PRUEBA 1: Agregar tareas válidas ---");// Imprime un encabezado para la prueba de agregar tareas válidas
        sistema.agregarTarea("Comprar alimentos para la semana", 3);// Agrega una tarea con prioridad 3
        sistema.agregarTarea("Estudiar para el examen de matemáticas", 1);// Agrega una tarea con prioridad 1 (máxima prioridad)
        sistema.agregarTarea("Hacer ejercicio", 2);// Agrega una tarea con prioridad 2
        sistema.agregarTarea("Llamar al médico", 4);// Agrega una tarea con prioridad 4
        sistema.agregarTarea("Leer un libro", 5);// Agrega una tarea con prioridad 5
        System.out.println("Total de tareas: " + sistema.obtenerTotalTareas());// Imprime el total de tareas después de agregar las tareas válidas
        
        // PRUEBA 2: Listar todas las tareas
        System.out.println("\n--- PRUEBA 2: Listar todas las tareas ---");// Imprime un encabezado para la prueba de listar todas las tareas
        sistema.listarTareas();// Lista todas las tareas en el sistema
        
        // PRUEBA 3: Buscar por ID existente
        System.out.println("\n--- PRUEBA 3: Buscar tarea con ID 3 ---");// Imprime un encabezado para la prueba de buscar una tarea por ID existente
        Tarea tareaEncontrada = sistema.buscarPorId(3);// Busca una tarea por su ID (en este caso, ID 3)
        if (tareaEncontrada != null) {// Si se encuentra la tarea, imprímela
            System.out.println("Tarea encontrada: " + tareaEncontrada);// Imprime la información de la tarea encontrada usando el método toString() de la clase Tarea
        } else {// Si no se encuentra la tarea, imprime un mensaje indicando que no se encontró
            System.out.println("Tarea no encontrada");// Imprime un mensaje indicando que no se encontró la tarea con el ID proporcionado
        }
        
        // PRUEBA 4: Buscar por ID no existente
        System.out.println("\n--- PRUEBA 4: Buscar tarea con ID 99 (no existe) ---");// Imprime un encabezado para la prueba de buscar una tarea por ID no existente
        tareaEncontrada = sistema.buscarPorId(99);// Busca una tarea por un ID que no existe (ID 99)
        if (tareaEncontrada != null) {// Si se encuentra la tarea, imprímela (esto no debería ocurrir en esta prueba)
            System.out.println("Tarea encontrada: " + tareaEncontrada);// Imprime la información de la tarea encontrada usando el método toString() de la clase Tarea (esto no debería ocurrir en esta prueba)
        } else {// Si no se encuentra la tarea, imprime un mensaje indicando que no se encontró (esto es lo esperado en esta prueba)
            System.out.println("Tarea no encontrada - Resultado esperado");// Imprime un mensaje indicando que no se encontró la tarea con el ID proporcionado, lo cual es el resultado esperado en esta prueba
        }
        
        // PRUEBA 5: Marcar tareas como completadas
        System.out.println("\n--- PRUEBA 5: Marcar tareas como completadas ---");// Imprime un encabezado para la prueba de marcar tareas como completadas
        sistema.marcarCompletada(1);// Marca la tarea con ID 1 como completada
        sistema.marcarCompletada(3);// Marca la tarea con ID 3 como completada
        sistema.marcarCompletada(99); // ID no existente
        
        // PRUEBA 6: Ver tareas pendientes
        System.out.println("\n--- PRUEBA 6: Ver tareas pendientes ---");// Imprime un encabezado para la prueba de ver tareas pendientes
        sistema.obtenerTareasPendientes();// Muestra las tareas que aún no han sido marcadas como completadas
        
        // PRUEBA 7: Ver tareas por prioridad
        System.out.println("\n--- PRUEBA 7: Ver tareas por prioridad ---");// Imprime un encabezado para la prueba de ver tareas por prioridad
        sistema.obtenerTareasPorPrioridad(1); // Máxima prioridad
        sistema.obtenerTareasPorPrioridad(5); // Mínima prioridad
        sistema.obtenerTareasPorPrioridad(6); // Prioridad inválida
        
        // PRUEBA 8: Eliminar una tarea
        System.out.println("\n--- PRUEBA 8: Eliminar tarea ID 5 ---");// Imprime un encabezado para la prueba de eliminar una tarea
        sistema.eliminarTarea(5);// Elimina la tarea con ID 5
        System.out.println("Total de tareas después de eliminar: " + sistema.obtenerTotalTareas());// Imprime el total de tareas después de eliminar una tarea
        
        // PRUEBA 9: Ver todas las tareas después de eliminar
        System.out.println("\n--- PRUEBA 9: Listar tareas después de eliminar ---");// Imprime un encabezado para la prueba de listar tareas después de eliminar una tarea
        sistema.listarTareas();// Lista todas las tareas para verificar que la tarea con ID 5 ha sido eliminada
        
        // PRUEBA 10: Agregar tarea con prioridad inválida
        System.out.println("\n--- PRUEBA 10: Agregar tarea con prioridad inválida ---");// Imprime un encabezado para la prueba de agregar una tarea con prioridad inválida
        sistema.agregarTarea("Tarea con prioridad 6", 6); // Prioridad inválida
        sistema.agregarTarea("Tarea con prioridad 0", 0); // Prioridad inválida
        
        // PRUEBA 11: Verificar IDs automáticos
        System.out.println("\n--- PRUEBA 11: Verificar IDs automáticos ---");// Imprime un encabezado para la prueba de verificar que los IDs se asignan automáticamente y de forma incremental
        sistema.agregarTarea("Nueva tarea después de eliminaciones", 2);// Agrega una nueva tarea para verificar que el ID se asigna automáticamente y de forma incremental después de eliminar tareas
        sistema.listarTareas();// Lista todas las tareas para verificar que la nueva tarea tiene un ID correcto (debería ser 6, ya que el ID 5 fue eliminado)
        
        // PRUEBA 12: Marcar todas como completadas y ver pendientes
        System.out.println("\n--- PRUEBA 12: Marcar todas como completadas ---");// Imprime un encabezado para la prueba de marcar todas las tareas como completadas y luego verificar que no hay tareas pendientes
        sistema.marcarCompletada(2);// Marca la tarea con ID 2 como completada
        sistema.marcarCompletada(4);// Marca la tarea con ID 4 como completada
        sistema.marcarCompletada(6);// Marca la tarea con ID 6 como completada
        sistema.obtenerTareasPendientes();// Verifica que no hay tareas pendientes después de marcar todas como completadas
        
        // PRUEBA 13: Verificar estado del sistema
        System.out.println("\n--- PRUEBA 13: Estado final del sistema ---");// Imprime un encabezado para la prueba de verificar el estado final del sistema, incluyendo el total de tareas y si el sistema está vacío
        System.out.println("Total de tareas: " + sistema.obtenerTotalTareas());// Imprime el total de tareas al final de todas las pruebas
        System.out.println("¿Sistema vacío? " + (sistema.estaVacio() ? "Sí" : "No"));// Imprime si el sistema está vacío o no al final de todas las pruebas
        
        System.out.println("\n=================================");// Imprime una línea de separación para mejorar la legibilidad de la salida
        System.out.println("FIN DE LAS PRUEBAS");// Imprime un mensaje indicando que se han completado todas las pruebas
        System.out.println("=================================");// Imprime una línea de separación para mejorar la legibilidad de la salida
    }// Método principal que ejecuta las pruebas del sistema

}// Complejidad: O(1) para operaciones básicas, O(n) para búsquedas y listados
