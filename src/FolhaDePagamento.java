import java.util.Scanner; //importa ferramenta Scanner (leitura do teclado/console)
import java.util.ArrayList; //importa a ferramenta ArrayList (Criação de listas)

public class FolhaDePagamento {
    public static void main (String[] args) { //Metodo principal
        Scanner teclado = new Scanner(System.in); //Objeto Scanner criado para leitura do teclado/console
        ArrayList<ColaboradorPadrao> lista = new ArrayList<>(); //Objeto ArrayList para criação da lista dos colaboradores

        /*Variavel declarada fora do laço para escopo global
         * Inicializada com 0 para evitar erros e bugs
         */
        int opcao = 0;

        /* Laço para menu inicial
         * Possibilita que o usuário cadastre vários colaboradores e gere a folha
         */
        do{
            System.out.println("\n--- SISTEMA DE CADASTRAMENTO E FOLHA DE PAGAMENTO ---\n");
            System.out.println("Informe o número da opção desejada (1, 2, 3, 4 ou 0)\n");
            System.out.println("Opção 1 - Cadastrar funcionário padrão");
            System.out.println("Opção 2 - Cadastrar fucionário comissionado");
            System.out.println("Opção 3 - Cadastrar funcionário por produção");
            System.out.println("Opção 4 - Gerar folha de pagamento");
            System.out.println("Opção 0 - Sair do programa\n");

            /* try-catch - Evita que o usuário digite uma letra ou caractere especial
             * Esse comentário é valido para todos try-catch
             */
            try {
                opcao = teclado.nextInt(); //Armazena o resultado digitado para validação
            }
            //Captura o erro/excessão (se caso for digitado letra ou caractere especial)
            catch (Exception e) {
                System.out.println("Erro! Apenas números são permitidos (1, 2, 3, 4 e 0)!");
                teclado.next(); //Limpa a entrada inválida
                opcao = -1; //Força a repetição
            }

            // Condicional para opções de cadastros
            switch (opcao) {

                // Comentários da case 1 é válido para todas as cases em diante
                case 1:
                    teclado.nextLine(); //Limpa o buffer e elimina o enter

                    //Variavel declarada e iniciada para evitar erro
                    String nomeFuncionario = "";

                    //Variavel declarada false para validar nome
                    boolean nomeValido = false;

                    //Estrutura de repetição para forçar a entrada correta para nome do colaborador
                    do {
                        System.out.print("Nome do Colaborador padrão: "); //Solicita nome do colaborador
                        nomeFuncionario = teclado.nextLine(); //Ler o nome digitado e armazena em nomeFuncionario

                        /* O metodo '.matches' é um comportamento da classe String que verifica se o texto
                         * segue um padrão (Regex)
                         * O padrão "([a-zA-ZÀ-ÿ ]+)" permite letras (maiúsculas/minúsculas), acentos e espaços
                         */
                        if (nomeFuncionario.matches("[a-zA-ZÀ-ÿ ]+")) {
                            nomeValido = true; //Sai do laço se o nome for valido
                        } else {
                            //Se não for válido, emite a mensagem de erro e repete novamente
                            System.out.println("Erro! O nome deve conter apenas letras e espaços.");
                        }
                    } while (!nomeValido); //permite repetir o laço enquanto o nome for inválido

                    //Variavel declarada negativa para entrar no laço while e validar numero de registro
                    int numeroRegistroFuncionario = -1;

                    //while criado para validar registro, evitando n° negativo, letras e caractere especial
                    while (numeroRegistroFuncionario <=0){

                        try {
                            System.out.print("Número do Registro do Colaborador padrão: ");
                            numeroRegistroFuncionario = teclado.nextInt();

                            if (numeroRegistroFuncionario <= 0) {
                                System.out.println("Erro! O registro deve ser um número positivo.");
                            }
                        } catch(Exception e){
                            System.out.println("Erro! É permitido apenas números!");
                            teclado.next();
                            opcao = -1;
                        }
                    }

                    /*Instanciação:
                     *Cria um novo objeto real na memória usando a palavra-chave 'new'
                     * 'novoFuncionarioPadrao' é uma instância da classe 'Colaborador'
                     */
                    ColaboradorPadrao novoColaboradorPadrao = new ColaboradorPadrao();

                    /*Atribuição de atributos:
                     * Acessamos as propriedades do objeto usado o ponto (.)
                     * E atribuímos a elas os valores que foram capturados e armazenados anteriormente pelo Scanner
                     */
                    novoColaboradorPadrao.nome = nomeFuncionario;
                    novoColaboradorPadrao.numeroRegistro = numeroRegistroFuncionario;

                    /*Armazenamento:
                     * O metodo .add() insere o objeto que acabamos de criar e preencher dentro da lista
                     */
                    lista.add(novoColaboradorPadrao);

                    //Mensagem final para confirmação do cadastro
                    System.out.println("--- Funcionário cadastrado com sucesso! ---\n");

                    break; //Encerra a case e pula fora da condicional

                case 2:
                    teclado.nextLine();

                    String nomeFuncionarioComissionado = "";
                    boolean nomeValidoComissionado = false;

                    do {
                        System.out.print("Nome do Colaborador Comissionado: ");
                        nomeFuncionarioComissionado = teclado.nextLine();

                        if (nomeFuncionarioComissionado.matches("[a-zA-ZÀ-ÿ ]+")) {
                            nomeValidoComissionado = true;
                        } else {
                            System.out.println("Erro! O nome deve conter apenas letras e espaços.");
                        }

                    } while (!nomeValidoComissionado);

                    int numeroRegistroFuncionarioComissionado = -1;

                    while (numeroRegistroFuncionarioComissionado <=0){
                        try {
                            System.out.print("Número do Registro do Colaborador Comissionado: ");
                            numeroRegistroFuncionarioComissionado = teclado.nextInt();

                            if (numeroRegistroFuncionarioComissionado <= 0) {
                                System.out.println("Erro! O registro deve ser um número positivo.");
                            }
                        } catch (Exception e) {
                            System.out.println("Erro! É permitido apenas número");
                            teclado.next();
                            numeroRegistroFuncionarioComissionado = -1;
                        }
                    }

                    double vendas = -1;

                    while (vendas < 0){
                        try {
                            System.out.print("Informe o valor vendido pelo comissionado (Não pode ser um valor negativo): R$ ");
                            vendas = teclado.nextDouble();

                            if (vendas < 0) { //Mensagem de erro para valores negativos
                                System.out.println("Erro! O valor das vendas não pode ser negativo");
                            }
                        } catch (Exception e) {
                            System.out.println("Erro! Apenas números são permitidos!");
                            teclado.next();
                            vendas = -1;
                        }
                    }

                    double percentual = -1;

                    while (percentual < 0){
                        try {
                            System.out.print("Qual percentual (%) para comissão (Não pode ser um valor negativo): ");
                            percentual = teclado.nextDouble();
                            if (percentual < 0){
                                System.out.println("Erro! O valor pencentual não pode ser negativo");
                            }
                        } catch (Exception e) {
                            System.out.println("Erro! Apenas números são permitidos!");
                            teclado.next();
                            percentual = -1;
                        }

                    }

                    /*Instanciação:
                     *Cria um novo objeto real na memória usando a palavra-chave 'new'
                     * 'novoFuncionarioPadrao' é uma instância da classe 'Colaborador'
                     */
                    ColaboradorComissionado novoComissionado = new ColaboradorComissionado();

                    /*Atribuição de atributos:
                     * Acessamos as propriedades do objeto usado o ponto (.)
                     * E atribuímos a elas os valores que foram capturados e armazenados anteriormente pelo Scanner
                     */
                    novoComissionado.nome = nomeFuncionarioComissionado;
                    novoComissionado.numeroRegistro = numeroRegistroFuncionarioComissionado;
                    novoComissionado.vendasRealizadas = vendas;
                    novoComissionado.percentualComissao = percentual;

                    /*Armazenamento:
                     * O metodo .add() insere o objeto que acabamos de criar e preencher dentro da lista
                     */
                    lista.add(novoComissionado);

                    System.out.println("--- Funcionário cadastrado com sucesso! ---\n");
                    break;

                case 3:
                    teclado.nextLine();

                    String nomeFuncionarioProducao = "";
                    boolean nomeValidoProducao = false;

                    do {
                        System.out.print("Nome do Colaborador por produção: ");
                        nomeFuncionarioProducao = teclado.nextLine();

                        if (nomeFuncionarioProducao.matches("[a-zA-ZÀ-ÿ ]+")) {
                            nomeValidoProducao = true;
                        } else {
                            System.out.println("Erro! O nome deve conter apenas letras e espaços.");
                        }

                    } while (!nomeValidoProducao);

                    int numeroRegistroFuncionarioProducao = -1;

                    while (numeroRegistroFuncionarioProducao <= 0){
                        try {
                            System.out.print("Número do Registro do Colaborador por produção: ");
                            numeroRegistroFuncionarioProducao = teclado.nextInt();
                            if (numeroRegistroFuncionarioProducao <= 0) {
                                System.out.println("Erro! O registro deve ser um número positivo.");
                            }
                        } catch (Exception e) {
                            System.out.println("Erro! É permitido apenas número");
                            teclado.next();
                            numeroRegistroFuncionarioProducao = -1;
                        }
                    }

                    double valorPeca = -1;

                    while (valorPeca <= 0) {
                        try {
                            System.out.print("Informe o valor por peça produzida (Não pode ser um valor negativo): R$ ");
                            valorPeca = teclado.nextDouble();
                            if (valorPeca <= 0) {
                                System.out.println("Erro! O valor das peças não pode ser negativo ou sem valor!");
                            }
                        } catch (Exception e) {
                            System.out.println("Erro! Apenas números são permitidos!");
                            teclado.next();
                            valorPeca = -1;
                        }
                    }

                    int pecasProduzidas = -1;

                    while (pecasProduzidas < 0) {
                        try {
                            System.out.print("Informe a quantidade de peças produzidas (Não pode ser um valor negativo): ");
                            pecasProduzidas = teclado.nextInt();
                            if (pecasProduzidas < 0) {
                                System.out.println("Erro! Quantidade de peças produzidas não pode ser um valor negativo!");
                            }
                        } catch (Exception e) {
                            System.out.println("Erro! Apenas números são permitidos!");
                            teclado.next();
                            pecasProduzidas = -1;
                        }
                    }
                    
                    /*Instanciação:
                     *Cria um novo objeto real na memória usando a palavra-chave 'new'
                     * 'novoFuncionarioPadrao' é uma instância da classe 'Colaborador'
                     */
                    ColaboradorProducao novoFuncionarioProducao = new ColaboradorProducao();

                    /*Atribuição de atributos:
                     * Acessamos as propriedades do objeto usado o ponto (.)
                     * E atribuímos a elas os valores que foram capturados e armazenados anteriormente pelo Scanner
                     */
                    novoFuncionarioProducao.nome = nomeFuncionarioProducao;
                    novoFuncionarioProducao.numeroRegistro = numeroRegistroFuncionarioProducao;
                    novoFuncionarioProducao.valorPorPeca = valorPeca;
                    novoFuncionarioProducao.quantidadeDePecasProduzidas = pecasProduzidas;

                    /*Armazenamento:
                     * O metodo .add() insere o objeto que acabamos de criar e preencher dentro da lista
                     */
                    lista.add(novoFuncionarioProducao);

                    System.out.println("--- Funcionário cadastrado com sucesso! ---\n");
                    break;

                // Case para geração da folha com as informações solicitadas
                case 4:
                    System.out.println("--- RELATÓRIO DE FOLHA DE PAGAMENTO ---\n"); //Título da folha

                    /* O metodo .size() do ArrayList identifica o tamanho atual da lista automaticamente
                     * Ele conta quantos objetos 'Colabolador' foram adicionados até agora
                     */
                    System.out.println("Total de colaboradores: " + lista.size());

                    /* Foreach (For especial), esta estrutura de repetição percorre toda a lista automaticamente
                     * A cada "volta", ele pega um objeto da 'lista' e o coloca temporariamente na variável 'c'.
                     */
                    for (ColaboradorPadrao c: lista){

                        // O ponto (.) permite acessar as propriedades 'nome' e 'numeroRegistro'
                        // que foram definidas na classe Colaborador
                        System.out.println("\nNome do Colaborador: " + c.nome);
                        System.out.println("Registro: " + c.numeroRegistro);

                        /* Polimorfismo: O Java chama o metodo 'calcularSalarioFinal'
                         * Devido ao Polimorfismo e à Sobrescrita, ele usará a fórmula específica da classe filha
                         * (Comissionado ou Produção) que estiver guardada naquele objeto 'c'
                         */
                        System.out.printf("Salário Final: R$ %.2f%n", c.calcularSalarioFinal());
                    }
                    break;

                //Case para encerramento do programa
                case 0:
                    System.out.print("Encerrando o sistema, tenha um bom dia!");
                    break;

                //Default padrão para erros de digitação ou opções não fornecidas
                default:
                    System.out.println("Opção inválida! Por favor tente novamente.\n");
                    break;
            }
        } while (opcao != 0 ); //while que permite repetir nosso laço até que a variavel 'opcao' seja igual a 0
    
    teclado.close();
    
    }
}