@get
Feature: Fetches a user list

  Background:
    * url urlBase
    * header x-api-key = 'reqres-free-v1'
  @obtenerUsuarios
  Scenario: get all user
    Given path '/users'
    When method get
    Then status 200
    And print response
    And match response.data[1].id == 2