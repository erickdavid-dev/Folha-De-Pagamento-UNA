/*
Classe base que representa um colaborador genérico
Esta é a superclasse que define os atributos comuns a todos os funcionários.
 */
public class ColaboradorPadrao {
    //Atributos básicos de identificação
    String nome = ""; //Iniciada sem caracter para evitar "lixo"
    int numeroRegistro = 0; //Iniciada com 0 para evitar "lixo"

    //Constante imutável que define o piso salarial para todos os cargos
    final double SALARIO_BASE = 2000.00;

    /*
    Metodo criado para cálculo do salário final
    Na classe base (padrão), retorna apenas o valor fixo,
    nas classes filhas será sobrescrito para incluir bônus ou produção.
     */
    public double calcularSalarioFinal() { return SALARIO_BASE; }
}