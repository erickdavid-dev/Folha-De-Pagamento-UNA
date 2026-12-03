/*
Classe filha que extende (herda) os dados da superclasse e adiciona bônus
Representa o colaborador comissionado
 */
public class ColaboradorComissionado extends ColaboradorPadrao {

    double vendasRealizadas = 0.0;
    double percentualComissao = 0.0;

    //Metodo com calculo para retornar o salario final com adição de percentual das vendas
    public double calcularSalarioFinal() {
        return SALARIO_BASE + (vendasRealizadas * percentualComissao/100);
    }
}