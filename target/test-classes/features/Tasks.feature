@TasksAll
Feature: CRUD de Tasks en CrudCrud

  Como usuario de CrudCrud
  Quiero gestionar tareas
  Para poder verificar que la API responde correctamente

  @CP01_Task @Tasks
  Scenario Outline: Crear una tarea exitosamente
    Given el actor establece el endpoint de tareas
    When el actor crea una tarea con "<titulo>"
    Then la respuesta debe ser exitosa

    Examples:
      | titulo           |
      | Mi primera tarea |
      | Otra tarea       |

  @CP02_Task @Tasks
  Scenario: Obtener todas las tareas
    Given el actor establece el endpoint de tareas
    When el actor obtiene todas las tareas
    Then la respuesta debe ser exitosa

  @CP03_Task @Tasks
  Scenario Outline: Actualizar una tarea existente
    Given el actor establece el endpoint de tareas
    And el actor crea una tarea con "<titulo_crear>"
    When el actor actualiza la tarea con nuevo título "<titulo_actualizado>"
    Then la respuesta debe ser exitosa

    Examples:
      | titulo_crear     | titulo_actualizado |
      | Tarea 1          | Tarea 1 actualizada|
      | Tarea 2          | Tarea 2 actualizada|
