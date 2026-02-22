Feature: Evaluating the Accuracy and Responsiveness of AI-Powered Chatbots

  Scenario: Greeting Test
    Given the user is on the chatbot homepage
    When the user types "Hello" into the chat input
    And the user clicks the send button
    Then the chatbot should respond within 3 seconds
    And the response should contain "Hello" or "Hi"

  Scenario: Factual Accuracy Test
    Given the user is on the chatbot homepage
    When the user types "What is the capital of France?" into the chat input
    And the user clicks the send button
    Then the chatbot should respond within 3 seconds
    And the response should contain "Paris"

  Scenario: Complex Query Test
    Given the user is on the chatbot homepage
    When the user types "Explain quantum physics" into the chat input
    And the user clicks the send button
    Then the chatbot should respond within 5 seconds
    And the response should contain "not completely sure"