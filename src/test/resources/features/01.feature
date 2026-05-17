# language: pt

Funcionalidade: Login

    Cenário: Realizar login com sucesso
        Dado que o usuário acessa a página de login
        Quando preencher um email e senha válidos
        Então o sistema deve exibir a mensagem de login efetuado com sucesso