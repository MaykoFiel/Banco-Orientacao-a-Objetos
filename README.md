

🏦 Sistema Bancário - Desafio de Orientação a Objetos (Java)
Este repositório contém uma implementação prática dos pilares da Programação Orientada a Objetos (POO) em Java. O projeto simula o funcionamento core de uma conta bancária, utilizando abstração para definir comportamentos comuns a diferentes tipos de contas.

🚀 Tecnologias Utilizadas
Java JDK 11+

Lógica de Programação

Conceitos de POO: Abstração, Herança e Encapsulamento.

📁 Estrutura do Código
O coração do projeto é a classe abstrata Conta.java. Ela foi projetada para garantir que:

Agência e Número: Sejam gerados automaticamente, simulando um sistema real.

Encapsulamento: O saldo e os dados sensíveis são protegidos, permitindo alteração apenas via métodos específicos.

Reutilização: Métodos como sacar, depositar e transferir são herdados por qualquer tipo de conta (Corrente ou Poupança).

🛠️ Funcionalidades
O sistema permite as seguintes operações financeiras:

Depósito: Aumenta o saldo da conta.

Saque: Deduz um valor do saldo atual.

Transferência: Realiza o saque em uma conta e o depósito automático em uma conta de destino.

Impressão de Extrato: Exibe as informações básicas (Agência, Número e Saldo) de forma formatada.
