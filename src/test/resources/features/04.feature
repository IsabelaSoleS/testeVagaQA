# language: pt

Funcionalidade: Compra

    Cenário: Realizar compra com sucesso
        Dado que o usuário insira um produto no carrinho
        Quando preencher os dados necessários para compra
        Então o sistema deve exibir uma mensagem de pedido realizado