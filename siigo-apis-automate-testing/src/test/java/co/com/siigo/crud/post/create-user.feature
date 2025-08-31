@post
Feature: Create User

  Background:
    * url urlBase
    * header x-api-key = 'reqres-free-v1'
  @crearUsuario
  Scenario: Create a new user successfully
    * def body = read('classpath:json/createUser.json')
    Given path '/register'
    And request body
    When method post
    Then status 200
    And print response