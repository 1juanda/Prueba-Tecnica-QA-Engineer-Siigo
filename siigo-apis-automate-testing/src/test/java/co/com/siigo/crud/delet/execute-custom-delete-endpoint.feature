@delet
Feature: Delete Custom Endpoint

  Background:
    * url 'https://reqres.in/api'
    * header x-api-key = 'reqres-free-v1'
  @eliminarRecurso
  Scenario: Eliminar un recurso personalizado
    Given path 'users/2'
    When method DELETE
    Then status 204
    And print response