Feature: Datepicker de JQuery UI
  Como usuario
  Quiero seleccionar fechas en el calendario
  Para reservar y validar reglas de entrada

  Background:
    Given que abro la página del Datepicker

  @escenario1
  Scenario: Reserva de una cita seleccionando una fecha en el calendario
    When cambio al iframe del demo
    And abro el calendario
    And selecciono el día 15 del mes actual
    Then la fecha seleccionada debe ser "08/15/2025"

  @escenario2
  Scenario: Selección de una fecha específica en un mes diferente
    When cambio al iframe del demo
    And abro el calendario
    And navego al próximo mes
    And selecciono el día 10 del mes actual
    Then la fecha seleccionada debe ser "09/10/2025"

  # Nota: El Datepicker de la demo permite tipear manualmente.
  # Este escenario valida que el valor final no quede con el texto manual y
  # que al seleccionar desde el calendario se establezca una fecha válida con formato.
  @escenario3
  Scenario: Validación de campo bloqueado (comportamiento esperado)
    When cambio al iframe del demo
    And intento ingresar manualmente la fecha "TEXTO INVALIDO"
    Then debo ver que el campo no queda con el valor manual "TEXTO INVALIDO" y luego selecciono 20
