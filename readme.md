# 🛒 Ecommerce Design Patterns Simulator

Este é um projeto prático desenvolvido em **Java** para aplicar e consolidar conhecimentos em **Design Patterns**. O simulador foca num fluxo simples de ecommerce, permitindo a gestão de produtos, escolha de estratégias de frete e finalização de compras.

## 🚀 Funcionalidades
- **Gestão de Carrinho:** Adição de produtos com nome, preço e peso.
- **Cálculo de Frete Dinâmico:** Escolha entre diferentes métodos de entrega.
- **Simulação de Checkout:** Fluxo para finalizar o pagamento.

## 🏗️ Design Patterns Aplicados

### 1. Strategy (Padrão de Estratégia)
Utilizado no **Cálculo de Frete**.
- **Problema:** O cálculo do frete muda dependendo da transportadora (Sedex, Grátis, Entrega Padrão).
- **Solução:** Criámos a interface `CalculadoraFrete`, permitindo que o carrinho mude o comportamento de cálculo em tempo de execução sem alterar o código interno.

### 2. Singleton
Pode ser aplicado no **Carrinho de Compras** para garantir que exista apenas uma instância do carrinho ativa durante a sessão do utilizador.