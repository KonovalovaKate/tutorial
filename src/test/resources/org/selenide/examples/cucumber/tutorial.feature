Feature: Site navigation

  Scenario: user can navigates to the Unix page on the Tutorials Point website

    Given an open browser with www.tutorialspoint.com
    When skip or accept consent popup
    Then find category
    Then find devops
    Then find Unix and verify

