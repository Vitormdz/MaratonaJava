package academy.devdojo.maratonajava.introducao;
/* Prática

Crie variáveis para os campos descritos abaixo entre <> e imprima a seguinte mensagem:

Eu <nome>, morando no endereço <endereço>,
confirmo que recebi o salário de <salario>, na data <data>
*/
public class Exercicio01TiposPrimitivos {
    public static void main(String[] args) {
    String nome = "Vitor";
    String endereco = "QNM 5";
    double salario = 5500.50;
    String dataRecebimentoSalario = "20/12/2026";
    String relatorio = "Eu "+nome+ ", morando no endereço "+endereco+" confirmo que recebi o salário de "+salario+" na data "+dataRecebimentoSalario;
    System.out.println(relatorio);
    }
}

