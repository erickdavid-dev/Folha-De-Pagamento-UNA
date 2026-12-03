/*
 *Classe filha que extende (herda) a superclasse adicionando bonus por peças produzidas
 *Representa o colaborador produtivo
 */
public class ColaboradorProducao extends ColaboradorPadrao {

    double valorPorPeca = 0.0;
    int quantidadeDePecasProduzidas = 0;

    //Metodo com calculo que retornar o salario final com adição de produção por peça
    public double calcularSalarioFinal() {
        return SALARIO_BASE + (valorPorPeca*quantidadeDePecasProduzidas);
    }
}