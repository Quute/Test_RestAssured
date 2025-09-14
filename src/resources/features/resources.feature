Feature: Common resources

  Background:
    Given base url "https://jsonplaceholder.typicode.com"

  Scenario Outline: GET list for <resource>
    When I GET "/<resource>"
    Then status code is 200

    Examples:
      | resource |
      | posts    |
      | comments |
      | users    |

  Scenario Outline: GET by id for <resource>/<id>
    When I GET "/<resource>/<id>"
    Then status code is 200

    Examples:
      | resource | id |
      | posts    | 1  |
      | comments | 1  |
      | users    | 1  |
