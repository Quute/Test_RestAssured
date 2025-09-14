Feature: JSONPlaceholder Posts API
  Background:
    Given base url "https://jsonplaceholder.typicode.com"

  Scenario: Get all posts
    When I GET "/posts"
    Then status code is 200
    And json array length is at least 100

  Scenario: Get one post
    When I GET "/posts/1"
    Then status code is 200
    And json path "id" is 1

  Scenario: Create a post
    And body:
      """
      {"title":"foo","body":"bar","userId":1}
      """
    When I POST "/posts"
    Then status code is 201
    And json path "id" exists
