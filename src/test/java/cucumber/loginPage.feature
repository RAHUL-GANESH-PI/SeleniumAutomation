Feature: Automating Login Page

  Scenario Outline: Login to browser and check title
  
 Given launch browser
 When Give "<userName>" and "<password>" and login
 Then Check the title of the page is "<Title>"
 Examples:
  | userName                  | password |      Title |
  | rahulganesh6945@gmail.com | newP@ssword1 | Let's Shop |

   Scenario Outline: Reset password and login
     Given launch browser
     When reset password for "<userName>" to "<password>"
     And login with the configured credentials
     Then Check the title of the page is "<Title>"

     Examples:
       | userName                  | password      | Title      |
       | rahulganesh6945@gmail.com | newP@ssword1 | Let's Shop |
