## Sistema de Folha de Pagamento 💻
Esse projeto é um sistema simples de cadastro de colaboradores e geração de folha de pagamento, desenvolvido em Java no VS Code. A ideia principal foi simular um ambiente básico de gestão de funcionários, permitindo cadastrar diferentes tipos de colaboradores e calcular seus salários de forma automática.

## Sobre o sistema ℹ️
O sistema funciona via console e apresenta um menu onde o usuário pode escolher entre cadastrar um colaborador padrão, comissionado ou por produção. Cada tipo possui suas próprias regras de cálculo salarial. Após os cadastros, também é possível gerar um relatório com a folha de pagamento completa, mostrando todos os colaboradores registrados e seus respectivos salários finais.

## Estrutura ⚙️
src/ <br>
├── FolhaDePagamento.java (classe principal com o menu) <br>
├── ColaboradorPadrao.java (classe base) <br>
├── ColaboradorComissionado.java (extends ColaboradorPadrao) <br>
└── ColaboradorProducao.java (extends ColaboradorPadrao)

## Conceitos aplicados 💡
Herança, polimorfismo e sobrescrita de métodos
Esses conceitos permitem que cada tipo de colaborador tenha seu próprio comportamento ao calcular o salário, mesmo sendo armazenado dentro de uma mesma lista. Essa estrutura foi feita utilizando ArrayList, o que permite armazenar dinamicamente os colaboradores cadastrados.

## Entrada e Validação 🚪🛡️
O projeto faz uso de Scanner para entrada de dados via teclado e implementa diversas validações para evitar erros, como impedir números negativos, letras em campos numéricos e nomes com caracteres inválidos. Também foi utilizado try-catch para tratar exceções e evitar que o sistema quebre com entradas incorretas.

## Conclusão ✔️
No geral, esse projeto tem como objetivo praticar a lógica de programação, reforçar conceitos de POO e simular uma aplicação real, servindo como base para projetos mais avançados no futuro.