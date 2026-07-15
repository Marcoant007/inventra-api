---
description: Cria ou ajusta um caso de uso do Inventra seguindo portas de entrada e saída, serviço de aplicação sem framework, invariantes de domínio e testes unitários. Use para comandos e consultas da camada application.
disable-model-invocation: true
---

Crie ou ajuste o caso de uso:

$ARGUMENTS

Procedimento:

1. inspecione a capacidade de negócio e padrões existentes;
2. defina input command/query e output;
3. defina ou reutilize a porta de entrada;
4. identifique as portas de saída mínimas;
5. implemente um application service sem Spring e sem JPA;
6. mantenha invariantes no domínio, não em controller ou repository;
7. represente erros de negócio de forma explícita e consistente;
8. crie testes unitários cobrindo sucesso e falhas;
9. configure o bean fora do núcleo quando necessário;
10. execute os testes.

Não crie interface sem fronteira real. Não faça o caso de uso retornar entidades JPA.
