Feature:
  Background: Precondicion
    Given Se navega a la pagina "https://the-internet.herokuapp.com/login"


  Scenario: Credenciales Incorrectas
    When Se completa el formulario con el username "alexmarinmendez" y el password "SuperSecretPassword!"
    Then Se verifica que el mensaje de error es "Your username is invalid!"