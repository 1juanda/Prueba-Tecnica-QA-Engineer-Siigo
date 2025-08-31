@put
Feature: Update User

  Background:
    * url urlBase
    * header x-api-key = 'reqres-free-v1'
  @actualizarUsuario
  Scenario: Update a user successfully
    Given path '/users/2'
    When method put
    Then status 200
    And print response