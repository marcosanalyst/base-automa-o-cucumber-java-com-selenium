# language: pt
Funcionalidade: Login
  Como usuário do site
  Eu quero entrar com credenciais válidas
  Para acessar o inventário

  @smoke
  Cenario: Login válido
    Dado que estou na página de login
    Quando faço login com usuario "standard_user" e senha "secret_sauce"
    Entao devo ver a página de inventário
